package com.acme.finance.closeops.consolidation.snapshot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a global consolidation draft. */
public record GlobalConsolidationDraftValidator(List<GlobalConsolidationDraftRule> rules) {
    public List<String> validate(GlobalConsolidationDraft item) {
        List<String> problems = new ArrayList<>();
        for (GlobalConsolidationDraftRule rule : rules) {
            List<String> found = rule.check(item);
            if (found.isEmpty()) {
                continue;
            }
            for (String problem : found) {
                problems.add(String.format("%s: %s", item.getCode(), problem));
            }
        }
        return problems;
    }

    public void requireValid(GlobalConsolidationDraft item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<GlobalConsolidationDraft> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (GlobalConsolidationDraft item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
