package com.acme.finance.taxops.taxlot.preference;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a primary tax lot threshold. */
public record PrimaryTaxLotThresholdValidator(List<PrimaryTaxLotThresholdRule> rules) {
    public List<String> validate(PrimaryTaxLotThreshold item) {
        List<String> problems = new ArrayList<>();
        for (PrimaryTaxLotThresholdRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(PrimaryTaxLotThreshold item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PrimaryTaxLotThreshold> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PrimaryTaxLotThreshold item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
