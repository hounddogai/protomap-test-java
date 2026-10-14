package com.acme.finance.regreport.filing.summary;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a filing claim. */
public record FilingClaimValidator(List<FilingClaimRule> rules) {
    public List<String> validate(FilingClaim item) {
        List<String> problems = new ArrayList<>();
        for (FilingClaimRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(FilingClaim item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<FilingClaim> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (FilingClaim item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
