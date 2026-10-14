package com.acme.finance.closeops.elimination.eliminationcycle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a elimination agreement. */
public record EliminationAgreementValidator(List<EliminationAgreementRule> rules) {
    public List<String> validate(EliminationAgreement item) {
        List<String> problems = new ArrayList<>();
        for (EliminationAgreementRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(EliminationAgreement item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<EliminationAgreement> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (EliminationAgreement item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
