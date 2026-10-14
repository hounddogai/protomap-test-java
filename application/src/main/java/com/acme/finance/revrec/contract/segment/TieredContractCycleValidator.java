package com.acme.finance.revrec.contract.segment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a tiered contract cycle. */
public record TieredContractCycleValidator(List<TieredContractCycleRule> rules) {
    public List<String> validate(TieredContractCycle item) {
        List<String> problems = new ArrayList<>();
        for (TieredContractCycleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(TieredContractCycle item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<TieredContractCycle> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (TieredContractCycle item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
