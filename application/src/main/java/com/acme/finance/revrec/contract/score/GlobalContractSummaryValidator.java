package com.acme.finance.revrec.contract.score;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a global contract summary. */
public record GlobalContractSummaryValidator(List<GlobalContractSummaryRule> rules) {
    public List<String> validate(GlobalContractSummary item) {
        List<String> problems = new ArrayList<>();
        for (GlobalContractSummaryRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(GlobalContractSummary item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<GlobalContractSummary> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (GlobalContractSummary item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
