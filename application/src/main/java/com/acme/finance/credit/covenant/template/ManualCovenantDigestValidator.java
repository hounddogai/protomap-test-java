package com.acme.finance.credit.covenant.template;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a manual covenant digest. */
public record ManualCovenantDigestValidator(List<ManualCovenantDigestRule> rules) {
    public List<String> validate(ManualCovenantDigest item) {
        List<String> problems = new ArrayList<>();
        for (ManualCovenantDigestRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ManualCovenantDigest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ManualCovenantDigest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ManualCovenantDigest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
