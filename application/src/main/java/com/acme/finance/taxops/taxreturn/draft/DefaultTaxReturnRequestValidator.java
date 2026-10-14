package com.acme.finance.taxops.taxreturn.draft;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a default tax return request. */
public record DefaultTaxReturnRequestValidator(List<DefaultTaxReturnRequestRule> rules) {
    public List<String> validate(DefaultTaxReturnRequest item) {
        List<String> problems = new ArrayList<>();
        for (DefaultTaxReturnRequestRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(DefaultTaxReturnRequest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<DefaultTaxReturnRequest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (DefaultTaxReturnRequest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
