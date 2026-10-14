package com.acme.finance.taxops.taxlot.variance;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a tax lot budget. */
public record TaxLotBudgetValidator(List<TaxLotBudgetRule> rules) {
    public List<String> validate(TaxLotBudget item) {
        List<String> problems = new ArrayList<>();
        for (TaxLotBudgetRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(TaxLotBudget item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<TaxLotBudget> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (TaxLotBudget item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
