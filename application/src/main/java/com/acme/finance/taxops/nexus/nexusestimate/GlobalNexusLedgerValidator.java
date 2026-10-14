package com.acme.finance.taxops.nexus.nexusestimate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a global nexus ledger. */
public record GlobalNexusLedgerValidator(List<GlobalNexusLedgerRule> rules) {
    public List<String> validate(GlobalNexusLedger item) {
        List<String> problems = new ArrayList<>();
        for (GlobalNexusLedgerRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(GlobalNexusLedger item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<GlobalNexusLedger> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (GlobalNexusLedger item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
