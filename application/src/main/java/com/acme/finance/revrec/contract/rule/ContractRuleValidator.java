package com.acme.finance.revrec.contract.rule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a contract rule. */
public record ContractRuleValidator(List<ContractRuleRule> rules) {
    public List<String> validate(ContractRule item) {
        List<String> problems = new ArrayList<>();
        for (ContractRuleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ContractRule item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ContractRule> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ContractRule item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
