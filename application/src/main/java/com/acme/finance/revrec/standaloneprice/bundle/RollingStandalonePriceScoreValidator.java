package com.acme.finance.revrec.standaloneprice.bundle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a rolling standalone price score. */
public record RollingStandalonePriceScoreValidator(List<RollingStandalonePriceScoreRule> rules) {
    public List<String> validate(RollingStandalonePriceScore item) {
        List<String> problems = new ArrayList<>();
        for (RollingStandalonePriceScoreRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RollingStandalonePriceScore item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RollingStandalonePriceScore> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RollingStandalonePriceScore item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
