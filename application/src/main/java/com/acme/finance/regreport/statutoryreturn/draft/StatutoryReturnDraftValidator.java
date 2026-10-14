package com.acme.finance.regreport.statutoryreturn.draft;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a statutory return draft. */
public record StatutoryReturnDraftValidator(List<StatutoryReturnDraftRule> rules) {
    public List<String> validate(StatutoryReturnDraft item) {
        List<String> problems = new ArrayList<>();
        for (StatutoryReturnDraftRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(StatutoryReturnDraft item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<StatutoryReturnDraft> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (StatutoryReturnDraft item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
