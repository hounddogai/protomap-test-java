package com.acme.finance.investor.fund.tier;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a global fund variance. */
public record GlobalFundVarianceValidator(List<GlobalFundVarianceRule> rules) {
    public List<String> validate(GlobalFundVariance item) {
        List<String> problems = new ArrayList<>();
        for (GlobalFundVarianceRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(GlobalFundVariance item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<GlobalFundVariance> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (GlobalFundVariance item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
