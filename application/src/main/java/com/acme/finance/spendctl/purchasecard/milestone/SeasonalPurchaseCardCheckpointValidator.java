package com.acme.finance.spendctl.purchasecard.milestone;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a seasonal purchase card checkpoint. */
public record SeasonalPurchaseCardCheckpointValidator(List<SeasonalPurchaseCardCheckpointRule> rules) {
    public List<String> validate(SeasonalPurchaseCardCheckpoint item) {
        List<String> problems = new ArrayList<>();
        for (SeasonalPurchaseCardCheckpointRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(SeasonalPurchaseCardCheckpoint item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<SeasonalPurchaseCardCheckpoint> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (SeasonalPurchaseCardCheckpoint item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
