with open("source.txt", "r") as source_file:
    words = source_file.read().lower().split()

with open("destination.txt", "w") as destination_file:
    destination_file.write(" ".join(sorted(words)))

print("Words have been sorted and written to 'destination.txt'.")
