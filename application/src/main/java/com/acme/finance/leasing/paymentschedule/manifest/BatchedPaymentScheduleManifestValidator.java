package com.acme.finance.leasing.paymentschedule.manifest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a batched payment schedule manifest. */
public record BatchedPaymentScheduleManifestValidator(List<BatchedPaymentScheduleManifestRule> rules) {
    public List<String> validate(BatchedPaymentScheduleManifest item) {
        List<String> problems = new ArrayList<>();
        for (BatchedPaymentScheduleManifestRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(BatchedPaymentScheduleManifest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<BatchedPaymentScheduleManifest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (BatchedPaymentScheduleManifest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
