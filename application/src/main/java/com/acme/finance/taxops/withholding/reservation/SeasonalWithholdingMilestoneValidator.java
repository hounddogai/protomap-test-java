package com.acme.finance.taxops.withholding.reservation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a seasonal withholding milestone. */
public record SeasonalWithholdingMilestoneValidator(List<SeasonalWithholdingMilestoneRule> rules) {
    public List<String> validate(SeasonalWithholdingMilestone item) {
        List<String> problems = new ArrayList<>();
        for (SeasonalWithholdingMilestoneRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(SeasonalWithholdingMilestone item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<SeasonalWithholdingMilestone> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (SeasonalWithholdingMilestone item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
