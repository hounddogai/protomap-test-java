package com.acme.finance.fpna.driver.claim;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a seasonal driver variance. */
public record SeasonalDriverVarianceValidator(List<SeasonalDriverVarianceRule> rules) {
    public List<String> validate(SeasonalDriverVariance item) {
        List<String> problems = new ArrayList<>();
        for (SeasonalDriverVarianceRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(SeasonalDriverVariance item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<SeasonalDriverVariance> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (SeasonalDriverVariance item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
