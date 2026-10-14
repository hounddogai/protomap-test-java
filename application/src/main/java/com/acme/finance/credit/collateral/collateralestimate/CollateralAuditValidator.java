package com.acme.finance.credit.collateral.collateralestimate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a collateral audit. */
public record CollateralAuditValidator(List<CollateralAuditRule> rules) {
    public List<String> validate(CollateralAudit item) {
        List<String> problems = new ArrayList<>();
        for (CollateralAuditRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CollateralAudit item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CollateralAudit> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CollateralAudit item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
