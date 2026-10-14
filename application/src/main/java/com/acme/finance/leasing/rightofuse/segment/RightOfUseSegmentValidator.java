package com.acme.finance.leasing.rightofuse.segment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a right of use segment. */
public record RightOfUseSegmentValidator(List<RightOfUseSegmentRule> rules) {
    public List<String> validate(RightOfUseSegment item) {
        List<String> problems = new ArrayList<>();
        for (RightOfUseSegmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RightOfUseSegment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RightOfUseSegment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RightOfUseSegment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
