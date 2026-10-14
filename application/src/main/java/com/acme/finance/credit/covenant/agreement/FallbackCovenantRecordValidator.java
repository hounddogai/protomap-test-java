package com.acme.finance.credit.covenant.agreement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a fallback covenant record. */
public record FallbackCovenantRecordValidator(List<FallbackCovenantRecordRule> rules) {
    public List<String> validate(FallbackCovenantRecord item) {
        List<String> problems = new ArrayList<>();
        for (FallbackCovenantRecordRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(FallbackCovenantRecord item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<FallbackCovenantRecord> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (FallbackCovenantRecord item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
