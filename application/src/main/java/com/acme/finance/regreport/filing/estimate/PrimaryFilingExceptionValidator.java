package com.acme.finance.regreport.filing.estimate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a primary filing exception. */
public record PrimaryFilingExceptionValidator(List<PrimaryFilingExceptionRule> rules) {
    public List<String> validate(PrimaryFilingException item) {
        List<String> problems = new ArrayList<>();
        for (PrimaryFilingExceptionRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PrimaryFilingException item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PrimaryFilingException> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PrimaryFilingException item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
