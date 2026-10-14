package com.acme.finance.taxops.taxreturn.returngroup;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a tax return variance. */
public record TaxReturnVarianceValidator(List<TaxReturnVarianceRule> rules) {
    public List<String> validate(TaxReturnVariance item) {
        List<String> problems = new ArrayList<>();
        for (TaxReturnVarianceRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(TaxReturnVariance item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<TaxReturnVariance> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (TaxReturnVariance item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
