package com.acme.finance.regreport.statutoryreturn.assignment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a seasonal statutory return ledger. */
public record SeasonalStatutoryReturnLedgerValidator(List<SeasonalStatutoryReturnLedgerRule> rules) {
    public List<String> validate(SeasonalStatutoryReturnLedger item) {
        List<String> problems = new ArrayList<>();
        for (SeasonalStatutoryReturnLedgerRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(SeasonalStatutoryReturnLedger item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<SeasonalStatutoryReturnLedger> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (SeasonalStatutoryReturnLedger item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
