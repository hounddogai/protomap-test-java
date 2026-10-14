package com.acme.finance.taxops.taxreturn.returnaudit;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a legacy tax return variance. */
public record LegacyTaxReturnVarianceValidator(List<LegacyTaxReturnVarianceRule> rules) {
    public List<String> validate(LegacyTaxReturnVariance item) {
        List<String> problems = new ArrayList<>();
        for (LegacyTaxReturnVarianceRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LegacyTaxReturnVariance item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LegacyTaxReturnVariance> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LegacyTaxReturnVariance item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
