package com.acme.finance.revrec.standaloneprice.score;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a standalone price score. */
public record StandalonePriceScoreValidator(List<StandalonePriceScoreRule> rules) {
    public List<String> validate(StandalonePriceScore item) {
        List<String> problems = new ArrayList<>();
        for (StandalonePriceScoreRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(StandalonePriceScore item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<StandalonePriceScore> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (StandalonePriceScore item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
