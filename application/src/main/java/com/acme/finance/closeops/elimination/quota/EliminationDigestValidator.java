package com.acme.finance.closeops.elimination.quota;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a elimination digest. */
public record EliminationDigestValidator(List<EliminationDigestRule> rules) {
    public List<String> validate(EliminationDigest item) {
        List<String> problems = new ArrayList<>();
        for (EliminationDigestRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(EliminationDigest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<EliminationDigest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (EliminationDigest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
