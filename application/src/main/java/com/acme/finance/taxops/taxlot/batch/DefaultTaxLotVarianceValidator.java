package com.acme.finance.taxops.taxlot.batch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a default tax lot variance. */
public record DefaultTaxLotVarianceValidator(List<DefaultTaxLotVarianceRule> rules) {
    public List<String> validate(DefaultTaxLotVariance item) {
        List<String> problems = new ArrayList<>();
        for (DefaultTaxLotVarianceRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(DefaultTaxLotVariance item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<DefaultTaxLotVariance> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (DefaultTaxLotVariance item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
