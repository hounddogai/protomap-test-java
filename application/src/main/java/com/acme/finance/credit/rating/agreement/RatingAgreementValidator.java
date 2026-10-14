package com.acme.finance.credit.rating.agreement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a rating agreement. */
public record RatingAgreementValidator(List<RatingAgreementRule> rules) {
    public List<String> validate(RatingAgreement item) {
        List<String> problems = new ArrayList<>();
        for (RatingAgreementRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RatingAgreement item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RatingAgreement> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RatingAgreement item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
