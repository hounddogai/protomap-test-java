package com.acme.finance.cashmgmt.liquidity.digest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a primary liquidity digest. */
public record PrimaryLiquidityDigestValidator(List<PrimaryLiquidityDigestRule> rules) {
    public List<String> validate(PrimaryLiquidityDigest item) {
        List<String> problems = new ArrayList<>();
        for (PrimaryLiquidityDigestRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PrimaryLiquidityDigest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PrimaryLiquidityDigest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PrimaryLiquidityDigest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
