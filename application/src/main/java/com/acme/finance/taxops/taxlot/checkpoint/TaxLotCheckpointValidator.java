package com.acme.finance.taxops.taxlot.checkpoint;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a tax lot checkpoint. */
public record TaxLotCheckpointValidator(List<TaxLotCheckpointRule> rules) {
    public List<String> validate(TaxLotCheckpoint item) {
        List<String> problems = new ArrayList<>();
        for (TaxLotCheckpointRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(TaxLotCheckpoint item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<TaxLotCheckpoint> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (TaxLotCheckpoint item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
