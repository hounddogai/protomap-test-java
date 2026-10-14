package com.acme.finance.regreport.statutoryreturn.digest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a statutory return digest. */
public record StatutoryReturnDigestValidator(List<StatutoryReturnDigestRule> rules) {
    public List<String> validate(StatutoryReturnDigest item) {
        List<String> problems = new ArrayList<>();
        for (StatutoryReturnDigestRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(StatutoryReturnDigest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<StatutoryReturnDigest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (StatutoryReturnDigest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
