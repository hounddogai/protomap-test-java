package com.acme.finance.taxops.taxlot.schedule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a tax lot target. */
public record TaxLotTargetValidator(List<TaxLotTargetRule> rules) {
    public List<String> validate(TaxLotTarget item) {
        List<String> problems = new ArrayList<>();
        for (TaxLotTargetRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(TaxLotTarget item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<TaxLotTarget> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (TaxLotTarget item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
