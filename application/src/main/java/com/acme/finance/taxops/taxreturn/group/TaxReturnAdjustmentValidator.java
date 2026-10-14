package com.acme.finance.taxops.taxreturn.group;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a tax return adjustment. */
public record TaxReturnAdjustmentValidator(List<TaxReturnAdjustmentRule> rules) {
    public List<String> validate(TaxReturnAdjustment item) {
        List<String> problems = new ArrayList<>();
        for (TaxReturnAdjustmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(TaxReturnAdjustment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<TaxReturnAdjustment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (TaxReturnAdjustment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
