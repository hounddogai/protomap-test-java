package com.acme.finance.regreport.statutoryreturn.variance;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a lenient statutory return agreement. */
public record LenientStatutoryReturnAgreementValidator(List<LenientStatutoryReturnAgreementRule> rules) {
    public List<String> validate(LenientStatutoryReturnAgreement item) {
        List<String> problems = new ArrayList<>();
        for (LenientStatutoryReturnAgreementRule rule : rules) {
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

    public void requireValid(LenientStatutoryReturnAgreement item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LenientStatutoryReturnAgreement> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LenientStatutoryReturnAgreement item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
