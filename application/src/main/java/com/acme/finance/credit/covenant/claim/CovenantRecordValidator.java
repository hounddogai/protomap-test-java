package com.acme.finance.credit.covenant.claim;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a covenant record. */
public record CovenantRecordValidator(List<CovenantRecordRule> rules) {
    public List<String> validate(CovenantRecord item) {
        List<String> problems = new ArrayList<>();
        for (CovenantRecordRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CovenantRecord item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CovenantRecord> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CovenantRecord item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
