package com.acme.finance.credit.collateral.batch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a manual collateral segment. */
public record ManualCollateralSegmentValidator(List<ManualCollateralSegmentRule> rules) {
    public List<String> validate(ManualCollateralSegment item) {
        List<String> problems = new ArrayList<>();
        for (ManualCollateralSegmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ManualCollateralSegment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ManualCollateralSegment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ManualCollateralSegment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
