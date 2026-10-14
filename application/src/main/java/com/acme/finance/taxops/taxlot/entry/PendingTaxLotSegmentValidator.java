package com.acme.finance.taxops.taxlot.entry;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a pending tax lot segment. */
public record PendingTaxLotSegmentValidator(List<PendingTaxLotSegmentRule> rules) {
    public List<String> validate(PendingTaxLotSegment item) {
        List<String> problems = new ArrayList<>();
        for (PendingTaxLotSegmentRule rule : rules) {
            List<String> found = rule.check(item);
            if (found.isEmpty()) {
                continue;
            }
            for (String problem : found) {
                problems.add(String.format("%s: %s", item.getCode(), problem));
            }
        }
        return problems;
    }

    public void requireValid(PendingTaxLotSegment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<PendingTaxLotSegment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (PendingTaxLotSegment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
