package com.acme.finance.closeops.accrual.digest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a scheduled accrual digest. */
public record ScheduledAccrualDigestValidator(List<ScheduledAccrualDigestRule> rules) {
    public List<String> validate(ScheduledAccrualDigest item) {
        List<String> problems = new ArrayList<>();
        for (ScheduledAccrualDigestRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ScheduledAccrualDigest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ScheduledAccrualDigest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ScheduledAccrualDigest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
