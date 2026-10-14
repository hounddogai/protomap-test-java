package com.acme.finance.revrec.contract.forecast;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a contract milestone. */
public record ContractMilestoneValidator(List<ContractMilestoneRule> rules) {
    public List<String> validate(ContractMilestone item) {
        List<String> problems = new ArrayList<>();
        for (ContractMilestoneRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ContractMilestone item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ContractMilestone> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ContractMilestone item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
