package com.acme.finance.taxops.provision.schedule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a provision agreement. */
public record ProvisionAgreementValidator(List<ProvisionAgreementRule> rules) {
    public List<String> validate(ProvisionAgreement item) {
        List<String> problems = new ArrayList<>();
        for (ProvisionAgreementRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ProvisionAgreement item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ProvisionAgreement> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ProvisionAgreement item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
