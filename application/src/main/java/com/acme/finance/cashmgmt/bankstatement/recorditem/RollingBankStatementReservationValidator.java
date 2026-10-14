package com.acme.finance.cashmgmt.bankstatement.recorditem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a rolling bank statement reservation. */
public record RollingBankStatementReservationValidator(List<RollingBankStatementReservationRule> rules) {
    public List<String> validate(RollingBankStatementReservation item) {
        List<String> problems = new ArrayList<>();
        for (RollingBankStatementReservationRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RollingBankStatementReservation item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RollingBankStatementReservation> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RollingBankStatementReservation item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
