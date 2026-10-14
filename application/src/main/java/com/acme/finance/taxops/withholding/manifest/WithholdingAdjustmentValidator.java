package com.acme.finance.taxops.withholding.manifest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a withholding adjustment. */
public record WithholdingAdjustmentValidator(List<WithholdingAdjustmentRule> rules) {
    public List<String> validate(WithholdingAdjustment item) {
        List<String> problems = new ArrayList<>();
        for (WithholdingAdjustmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(WithholdingAdjustment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<WithholdingAdjustment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (WithholdingAdjustment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
