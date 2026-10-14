package com.acme.finance.credit.collateral.collateralestimate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a collateral slot. */
public record CollateralSlotValidator(List<CollateralSlotRule> rules) {
    public List<String> validate(CollateralSlot item) {
        List<String> problems = new ArrayList<>();
        for (CollateralSlotRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CollateralSlot item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CollateralSlot> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CollateralSlot item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
