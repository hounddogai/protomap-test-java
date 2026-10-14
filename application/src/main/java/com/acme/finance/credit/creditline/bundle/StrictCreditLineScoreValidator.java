package com.acme.finance.credit.creditline.bundle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a strict credit line score. */
public record StrictCreditLineScoreValidator(List<StrictCreditLineScoreRule> rules) {
    public List<String> validate(StrictCreditLineScore item) {
        List<String> problems = new ArrayList<>();
        for (StrictCreditLineScoreRule rule : rules) {
            List<String> found = rule.check(item);
            if (found.isEmpty()) {
                continue;
            }
            for (String problem : found) {
                problems.add(String.format("%s: %s", item.getCode(), problem));
            }
        }
        return problems;
    }

    public void requireValid(StrictCreditLineScore item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<StrictCreditLineScore> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (StrictCreditLineScore item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
