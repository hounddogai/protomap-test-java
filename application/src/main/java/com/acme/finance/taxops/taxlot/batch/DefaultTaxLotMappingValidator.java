package com.acme.finance.taxops.taxlot.batch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a default tax lot mapping. */
public record DefaultTaxLotMappingValidator(List<DefaultTaxLotMappingRule> rules) {
    public List<String> validate(DefaultTaxLotMapping item) {
        List<String> problems = new ArrayList<>();
        for (DefaultTaxLotMappingRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(DefaultTaxLotMapping item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<DefaultTaxLotMapping> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (DefaultTaxLotMapping item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
