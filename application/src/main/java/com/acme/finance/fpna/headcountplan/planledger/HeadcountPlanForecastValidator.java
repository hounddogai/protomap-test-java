package com.acme.finance.fpna.headcountplan.planledger;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a headcount plan forecast. */
public record HeadcountPlanForecastValidator(List<HeadcountPlanForecastRule> rules) {
    public List<String> validate(HeadcountPlanForecast item) {
        List<String> problems = new ArrayList<>();
        for (HeadcountPlanForecastRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(HeadcountPlanForecast item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<HeadcountPlanForecast> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (HeadcountPlanForecast item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
