package com.acme.finance.investor.capitalcall.template;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a default capital call slot. */
public record DefaultCapitalCallSlotValidatorExtra(List<DefaultCapitalCallSlotRule> rules) {
    public List<String> validate(DefaultCapitalCallSlot item) {
        List<String> problems = new ArrayList<>();
        for (DefaultCapitalCallSlotRule rule : rules) {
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

    public void requireValid(DefaultCapitalCallSlot item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<DefaultCapitalCallSlot> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (DefaultCapitalCallSlot item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
