package com.acme.finance.credit.creditline.recorditem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a credit line summary. */
public record CreditLineSummaryValidator(List<CreditLineSummaryRule> rules) {
    public List<String> validate(CreditLineSummary item) {
        List<String> problems = new ArrayList<>();
        for (CreditLineSummaryRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CreditLineSummary item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CreditLineSummary> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CreditLineSummary item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
