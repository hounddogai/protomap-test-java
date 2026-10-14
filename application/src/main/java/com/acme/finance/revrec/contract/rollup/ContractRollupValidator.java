package com.acme.finance.revrec.contract.rollup;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a contract rollup. */
public record ContractRollupValidator(List<ContractRollupRule> rules) {
    public List<String> validate(ContractRollup item) {
        List<String> problems = new ArrayList<>();
        for (ContractRollupRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ContractRollup item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ContractRollup> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ContractRollup item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
