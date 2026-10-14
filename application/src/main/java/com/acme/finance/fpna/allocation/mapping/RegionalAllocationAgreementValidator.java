package com.acme.finance.fpna.allocation.mapping;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a regional allocation agreement. */
public record RegionalAllocationAgreementValidator(List<RegionalAllocationAgreementRule> rules) {
    public List<String> validate(RegionalAllocationAgreement item) {
        List<String> problems = new ArrayList<>();
        for (RegionalAllocationAgreementRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RegionalAllocationAgreement item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RegionalAllocationAgreement> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RegionalAllocationAgreement item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
