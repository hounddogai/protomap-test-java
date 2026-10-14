package com.acme.finance.revrec.contract.recorditem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a contract allocation. */
public record ContractAllocationValidator(List<ContractAllocationRule> rules) {
    public List<String> validate(ContractAllocation item) {
        List<String> problems = new ArrayList<>();
        for (ContractAllocationRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ContractAllocation item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ContractAllocation> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ContractAllocation item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
