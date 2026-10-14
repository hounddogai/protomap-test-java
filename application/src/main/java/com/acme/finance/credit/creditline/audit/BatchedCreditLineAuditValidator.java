package com.acme.finance.credit.creditline.audit;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a batched credit line audit. */
public record BatchedCreditLineAuditValidator(List<BatchedCreditLineAuditRule> rules) {
    public List<String> validate(BatchedCreditLineAudit item) {
        List<String> problems = new ArrayList<>();
        for (BatchedCreditLineAuditRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(BatchedCreditLineAudit item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<BatchedCreditLineAudit> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (BatchedCreditLineAudit item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
