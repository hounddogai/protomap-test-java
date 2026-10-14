package com.acme.finance.revrec.contract.variance;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a contract variance. */
public record ContractVarianceValidator(List<ContractVarianceRule> rules) {
    public List<String> validate(ContractVariance item) {
        List<String> problems = new ArrayList<>();
        for (ContractVarianceRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ContractVariance item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ContractVariance> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ContractVariance item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
