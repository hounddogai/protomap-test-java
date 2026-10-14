package com.acme.finance.taxops.taxlot.checkpoint;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a tax lot mapping. */
public record TaxLotMappingValidator(List<TaxLotMappingRule> rules) {
    public List<String> validate(TaxLotMapping item) {
        List<String> problems = new ArrayList<>();
        for (TaxLotMappingRule rule : rules) {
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

    public void requireValid(TaxLotMapping item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<TaxLotMapping> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (TaxLotMapping item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
