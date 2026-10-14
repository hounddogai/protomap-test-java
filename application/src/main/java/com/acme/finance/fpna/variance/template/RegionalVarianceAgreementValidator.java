package com.acme.finance.fpna.variance.template;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a regional variance agreement. */
public record RegionalVarianceAgreementValidator(List<RegionalVarianceAgreementRule> rules) {
    public List<String> validate(RegionalVarianceAgreement item) {
        List<String> problems = new ArrayList<>();
        for (RegionalVarianceAgreementRule rule : rules) {
            List<String> found = rule.check(item);
            if (found.isEmpty()) {
                continue;
            }
            for (String problem : found) {
                problems.add(String.format("%s: %s", item.getCode(), problem));
            }
        }
        return problems;
    }

    public void requireValid(RegionalVarianceAgreement item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RegionalVarianceAgreement> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RegionalVarianceAgreement item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
