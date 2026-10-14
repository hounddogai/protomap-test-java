package com.acme.finance.cashmgmt.liquidity.mapping;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a liquidity agreement. */
public record LiquidityAgreementValidator(List<LiquidityAgreementRule> rules) {
    public List<String> validate(LiquidityAgreement item) {
        List<String> problems = new ArrayList<>();
        for (LiquidityAgreementRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LiquidityAgreement item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LiquidityAgreement> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LiquidityAgreement item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
