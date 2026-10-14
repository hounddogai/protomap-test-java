package com.acme.finance.taxops.taxlot.forecast;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a tax lot adjustment. */
public record TaxLotAdjustmentValidator(List<TaxLotAdjustmentRule> rules) {
    public List<String> validate(TaxLotAdjustment item) {
        List<String> problems = new ArrayList<>();
        for (TaxLotAdjustmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(TaxLotAdjustment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<TaxLotAdjustment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (TaxLotAdjustment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
