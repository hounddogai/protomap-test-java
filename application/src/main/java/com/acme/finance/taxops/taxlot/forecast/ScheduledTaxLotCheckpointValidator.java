package com.acme.finance.taxops.taxlot.forecast;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a scheduled tax lot checkpoint. */
public record ScheduledTaxLotCheckpointValidator(List<ScheduledTaxLotCheckpointRule> rules) {
    public List<String> validate(ScheduledTaxLotCheckpoint item) {
        List<String> problems = new ArrayList<>();
        for (ScheduledTaxLotCheckpointRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ScheduledTaxLotCheckpoint item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ScheduledTaxLotCheckpoint> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ScheduledTaxLotCheckpoint item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
