package com.acme.finance.taxops.withholding.forecast;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a withholding plan. */
public record WithholdingPlanValidator(List<WithholdingPlanRule> rules) {
    public List<String> validate(WithholdingPlan item) {
        List<String> problems = new ArrayList<>();
        for (WithholdingPlanRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(WithholdingPlan item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<WithholdingPlan> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (WithholdingPlan item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
