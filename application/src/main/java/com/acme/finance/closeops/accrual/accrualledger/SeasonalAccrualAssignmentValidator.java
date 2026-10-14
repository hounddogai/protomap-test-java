package com.acme.finance.closeops.accrual.accrualledger;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a seasonal accrual assignment. */
public record SeasonalAccrualAssignmentValidator(List<SeasonalAccrualAssignmentRule> rules) {
    public List<String> validate(SeasonalAccrualAssignment item) {
        List<String> problems = new ArrayList<>();
        for (SeasonalAccrualAssignmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(SeasonalAccrualAssignment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<SeasonalAccrualAssignment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (SeasonalAccrualAssignment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
