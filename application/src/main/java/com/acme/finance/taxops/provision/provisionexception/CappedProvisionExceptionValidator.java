package com.acme.finance.taxops.provision.provisionexception;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a capped provision exception. */
public record CappedProvisionExceptionValidator(List<CappedProvisionExceptionRule> rules) {
    public List<String> validate(CappedProvisionException item) {
        List<String> problems = new ArrayList<>();
        for (CappedProvisionExceptionRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CappedProvisionException item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CappedProvisionException> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CappedProvisionException item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
