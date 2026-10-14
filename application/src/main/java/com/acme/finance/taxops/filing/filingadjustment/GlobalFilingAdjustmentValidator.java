package com.acme.finance.taxops.filing.filingadjustment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a global filing adjustment. */
public record GlobalFilingAdjustmentValidator(List<GlobalFilingAdjustmentRule> rules) {
    public List<String> validate(GlobalFilingAdjustment item) {
        List<String> problems = new ArrayList<>();
        for (GlobalFilingAdjustmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(GlobalFilingAdjustment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<GlobalFilingAdjustment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (GlobalFilingAdjustment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
