package com.acme.finance.closeops.periodclose.tier;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a global period close notice. */
public record GlobalPeriodCloseNoticeValidator(List<GlobalPeriodCloseNoticeRule> rules) {
    public List<String> validate(GlobalPeriodCloseNotice item) {
        List<String> problems = new ArrayList<>();
        for (GlobalPeriodCloseNoticeRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(GlobalPeriodCloseNotice item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<GlobalPeriodCloseNotice> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (GlobalPeriodCloseNotice item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
