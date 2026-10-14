package com.acme.finance.leasing.rightofuse.draft;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a right of use record. */
public record RightOfUseRecordValidator(List<RightOfUseRecordRule> rules) {
    public List<String> validate(RightOfUseRecord item) {
        List<String> problems = new ArrayList<>();
        for (RightOfUseRecordRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RightOfUseRecord item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RightOfUseRecord> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RightOfUseRecord item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
