package com.acme.finance.leasing.rightofuse.request;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a rolling right of use record. */
public record RollingRightOfUseRecordValidator(List<RollingRightOfUseRecordRule> rules) {
    public List<String> validate(RollingRightOfUseRecord item) {
        List<String> problems = new ArrayList<>();
        for (RollingRightOfUseRecordRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RollingRightOfUseRecord item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RollingRightOfUseRecord> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RollingRightOfUseRecord item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
