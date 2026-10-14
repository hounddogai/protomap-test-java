package com.acme.finance.cashmgmt.liquidity.liquidityrequest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a seasonal liquidity request. */
public record SeasonalLiquidityRequestValidator(List<SeasonalLiquidityRequestRule> rules) {
    public List<String> validate(SeasonalLiquidityRequest item) {
        List<String> problems = new ArrayList<>();
        for (SeasonalLiquidityRequestRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(SeasonalLiquidityRequest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<SeasonalLiquidityRequest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (SeasonalLiquidityRequest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
