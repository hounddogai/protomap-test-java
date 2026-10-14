package com.acme.finance.revrec.contract.allocation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a manual contract allocation. */
public record ManualContractAllocationValidator(List<ManualContractAllocationRule> rules) {
    public List<String> validate(ManualContractAllocation item) {
        List<String> problems = new ArrayList<>();
        for (ManualContractAllocationRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ManualContractAllocation item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ManualContractAllocation> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ManualContractAllocation item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
