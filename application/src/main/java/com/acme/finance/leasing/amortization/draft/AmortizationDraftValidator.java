package com.acme.finance.leasing.amortization.draft;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a amortization draft. */
public record AmortizationDraftValidator(List<AmortizationDraftRule> rules) {
    public List<String> validate(AmortizationDraft item) {
        List<String> problems = new ArrayList<>();
        for (AmortizationDraftRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AmortizationDraft item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AmortizationDraft> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AmortizationDraft item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
