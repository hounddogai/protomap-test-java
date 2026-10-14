package com.acme.finance.credit.covenant.rollup;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a covenant digest. */
public record CovenantDigestValidator(List<CovenantDigestRule> rules) {
    public List<String> validate(CovenantDigest item) {
        List<String> problems = new ArrayList<>();
        for (CovenantDigestRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CovenantDigest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CovenantDigest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CovenantDigest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
