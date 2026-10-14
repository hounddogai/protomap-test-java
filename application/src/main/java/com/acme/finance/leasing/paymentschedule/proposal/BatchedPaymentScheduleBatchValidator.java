package com.acme.finance.leasing.paymentschedule.proposal;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a batched payment schedule batch. */
public record BatchedPaymentScheduleBatchValidator(List<BatchedPaymentScheduleBatchRule> rules) {
    public List<String> validate(BatchedPaymentScheduleBatch item) {
        List<String> problems = new ArrayList<>();
        for (BatchedPaymentScheduleBatchRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(BatchedPaymentScheduleBatch item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<BatchedPaymentScheduleBatch> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (BatchedPaymentScheduleBatch item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
