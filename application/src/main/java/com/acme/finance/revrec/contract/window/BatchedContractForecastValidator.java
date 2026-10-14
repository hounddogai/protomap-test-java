package com.acme.finance.revrec.contract.window;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a batched contract forecast. */
public record BatchedContractForecastValidator(List<BatchedContractForecastRule> rules) {
    public List<String> validate(BatchedContractForecast item) {
        List<String> problems = new ArrayList<>();
        for (BatchedContractForecastRule rule : rules) {
            List<String> found = rule.check(item);
            if (found.isEmpty()) {
                continue;
            }
            for (String problem : found) {
                problems.add(String.format("%s: %s", item.getCode(), problem));
            }
        }
        return problems;
    }

    public void requireValid(BatchedContractForecast item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<BatchedContractForecast> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (BatchedContractForecast item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
