package com.acme.finance.revrec.standaloneprice.estimate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a standalone price audit. */
public record StandalonePriceAuditValidator(List<StandalonePriceAuditRule> rules) {
    public List<String> validate(StandalonePriceAudit item) {
        List<String> problems = new ArrayList<>();
        for (StandalonePriceAuditRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(StandalonePriceAudit item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<StandalonePriceAudit> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (StandalonePriceAudit item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
