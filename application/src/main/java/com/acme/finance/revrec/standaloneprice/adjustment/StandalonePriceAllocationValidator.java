package com.acme.finance.revrec.standaloneprice.adjustment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a standalone price allocation. */
public record StandalonePriceAllocationValidator(List<StandalonePriceAllocationRule> rules) {
    public List<String> validate(StandalonePriceAllocation item) {
        List<String> problems = new ArrayList<>();
        for (StandalonePriceAllocationRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(StandalonePriceAllocation item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<StandalonePriceAllocation> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (StandalonePriceAllocation item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
