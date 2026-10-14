package com.acme.finance.revrec.contract.baseline;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a fallback contract exception. */
public record FallbackContractExceptionValidator(List<FallbackContractExceptionRule> rules) {
    public List<String> validate(FallbackContractException item) {
        List<String> problems = new ArrayList<>();
        for (FallbackContractExceptionRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(FallbackContractException item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<FallbackContractException> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (FallbackContractException item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
