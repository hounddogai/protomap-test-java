package com.acme.finance.regreport.filing.template;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a filing segment. */
public record FilingSegmentValidator(List<FilingSegmentRule> rules) {
    public List<String> validate(FilingSegment item) {
        List<String> problems = new ArrayList<>();
        for (FilingSegmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(FilingSegment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<FilingSegment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (FilingSegment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
