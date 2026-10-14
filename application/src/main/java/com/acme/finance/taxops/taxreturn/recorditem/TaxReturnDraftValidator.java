package com.acme.finance.taxops.taxreturn.recorditem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a tax return draft. */
public record TaxReturnDraftValidator(List<TaxReturnDraftRule> rules) {
    public List<String> validate(TaxReturnDraft item) {
        List<String> problems = new ArrayList<>();
        for (TaxReturnDraftRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(TaxReturnDraft item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<TaxReturnDraft> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (TaxReturnDraft item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
