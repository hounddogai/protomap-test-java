package com.acme.finance.closeops.journal.journalpolicy;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a journal template. */
public record JournalTemplateValidator(List<JournalTemplateRule> rules) {
    public List<String> validate(JournalTemplate item) {
        List<String> problems = new ArrayList<>();
        for (JournalTemplateRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(JournalTemplate item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<JournalTemplate> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (JournalTemplate item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
