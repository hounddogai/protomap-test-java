package com.acme.finance.cashmgmt.liquidity.liquiditytier;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a manual liquidity schedule. */
public record ManualLiquidityScheduleValidator(List<ManualLiquidityScheduleRule> rules) {
    public List<String> validate(ManualLiquiditySchedule item) {
        List<String> problems = new ArrayList<>();
        for (ManualLiquidityScheduleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ManualLiquiditySchedule item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ManualLiquiditySchedule> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ManualLiquiditySchedule item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
