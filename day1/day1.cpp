#include <iostream>
#include <fstream>
#include <string>
#include <map>
#include <vector>
#include <algorithm>

int main(int argc, char* argv[]) {

	std::map<std::string, int> frequencies;
	std::string filename = argv[1];

	std::cout << filename << std::endl;

	std::ifstream file(filename);

	if (!file.is_open()) {
		std::cerr << "Error: could not open file.\n";
		return 1;
	}

	std::string line;
	while (std::getline(file, line)) {
		frequencies[line] += 1;	
	}
	std::vector<std::pair<std::string, int>> sorted(frequencies.begin(), frequencies.end());

	std::sort(sorted.begin(), sorted.end(), [](const auto& a, const auto& b) {
		return a.second > b.second;
	});

	int output = 1;
	for (size_t i = 0; i < 3; ++i) {
		std::cout << sorted[i].first << ": " << sorted[i].second << std::endl;
		output *= std::stoi(sorted[i].first);
	}
	
	std::cout << output << std::endl;

	file.close();
	return 0;
}

