package com.acme.finance.cashmgmt.liquidity.mapping;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a capped liquidity agreement. */
public record CappedLiquidityAgreementValidator(List<CappedLiquidityAgreementRule> rules) {
    public List<String> validate(CappedLiquidityAgreement item) {
        List<String> problems = new ArrayList<>();
        for (CappedLiquidityAgreementRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CappedLiquidityAgreement item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CappedLiquidityAgreement> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CappedLiquidityAgreement item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
