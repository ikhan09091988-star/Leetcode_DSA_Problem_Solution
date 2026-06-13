def merge(intervals):

    # Step 1: Sort intervals based on start value
    intervals.sort(key=lambda x: x[0])

    result = []

    # Step 2: Take first interval as current
    current = intervals[0]

    # Step 3: Traverse remaining intervals
    for i in range(1, len(intervals)):

        # Overlap condition
        if intervals[i][0] <= current[1]:

            # Merge intervals
            current[1] = max(current[1], intervals[i][1])

        else:
            # No overlap
            result.append(current)

            # Move current to next interval
            current = intervals[i]

    # Add last interval
    result.append(current)

    return result


# Input
intervals = [
    [2,6],
    [1,3],
    [15,18],
    [8,10]
]

# Output
print(merge(intervals))