package com.acme.finance.investor.fund.variance;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a regional fund claim. */
public record RegionalFundClaimValidator(List<RegionalFundClaimRule> rules) {
    public List<String> validate(RegionalFundClaim item) {
        List<String> problems = new ArrayList<>();
        for (RegionalFundClaimRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RegionalFundClaim item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RegionalFundClaim> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RegionalFundClaim item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
