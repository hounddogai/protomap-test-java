package com.acme.finance.taxops.taxlot.plan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a strict tax lot agreement. */
public record StrictTaxLotAgreementValidator(List<StrictTaxLotAgreementRule> rules) {
    public List<String> validate(StrictTaxLotAgreement item) {
        List<String> problems = new ArrayList<>();
        for (StrictTaxLotAgreementRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(StrictTaxLotAgreement item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<StrictTaxLotAgreement> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (StrictTaxLotAgreement item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
