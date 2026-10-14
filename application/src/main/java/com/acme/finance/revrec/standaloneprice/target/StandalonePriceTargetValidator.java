package com.acme.finance.revrec.standaloneprice.target;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a standalone price target. */
public record StandalonePriceTargetValidator(List<StandalonePriceTargetRule> rules) {
    public List<String> validate(StandalonePriceTarget item) {
        List<String> problems = new ArrayList<>();
        for (StandalonePriceTargetRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(StandalonePriceTarget item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<StandalonePriceTarget> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (StandalonePriceTarget item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
