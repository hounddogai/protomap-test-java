package com.acme.finance.fpna.planversion.versionrollup;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a plan version audit. */
public record PlanVersionAuditValidator(List<PlanVersionAuditRule> rules) {
    public List<String> validate(PlanVersionAudit item) {
        List<String> problems = new ArrayList<>();
        for (PlanVersionAuditRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PlanVersionAudit item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PlanVersionAudit> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PlanVersionAudit item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
