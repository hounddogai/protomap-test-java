package com.acme.finance.credit.creditline.quota;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a manual credit line score. */
public record ManualCreditLineScoreValidator(List<ManualCreditLineScoreRule> rules) {
    public List<String> validate(ManualCreditLineScore item) {
        List<String> problems = new ArrayList<>();
        for (ManualCreditLineScoreRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ManualCreditLineScore item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ManualCreditLineScore> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ManualCreditLineScore item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
