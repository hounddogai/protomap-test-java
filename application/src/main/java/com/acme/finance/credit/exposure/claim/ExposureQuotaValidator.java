package com.acme.finance.credit.exposure.claim;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a exposure quota. */
public record ExposureQuotaValidator(List<ExposureQuotaRule> rules) {
    public List<String> validate(ExposureQuota item) {
        List<String> problems = new ArrayList<>();
        for (ExposureQuotaRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ExposureQuota item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ExposureQuota> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ExposureQuota item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
