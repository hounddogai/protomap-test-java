package com.acme.finance.leasing.rightofuse.useplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a primary right of use quota. */
public record PrimaryRightOfUseQuotaValidator(List<PrimaryRightOfUseQuotaRule> rules) {
    public List<String> validate(PrimaryRightOfUseQuota item) {
        List<String> problems = new ArrayList<>();
        for (PrimaryRightOfUseQuotaRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PrimaryRightOfUseQuota item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PrimaryRightOfUseQuota> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PrimaryRightOfUseQuota item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
