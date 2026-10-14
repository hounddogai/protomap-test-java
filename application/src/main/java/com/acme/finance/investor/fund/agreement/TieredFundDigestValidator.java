package com.acme.finance.investor.fund.agreement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a tiered fund digest. */
public record TieredFundDigestValidator(List<TieredFundDigestRule> rules) {
    public List<String> validate(TieredFundDigest item) {
        List<String> problems = new ArrayList<>();
        for (TieredFundDigestRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(TieredFundDigest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<TieredFundDigest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (TieredFundDigest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
