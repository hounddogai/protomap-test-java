package com.acme.finance.revrec.contract.contractbundle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a batched contract bundle. */
public record BatchedContractBundleValidator(List<BatchedContractBundleRule> rules) {
    public List<String> validate(BatchedContractBundle item) {
        List<String> problems = new ArrayList<>();
        for (BatchedContractBundleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(BatchedContractBundle item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<BatchedContractBundle> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (BatchedContractBundle item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
