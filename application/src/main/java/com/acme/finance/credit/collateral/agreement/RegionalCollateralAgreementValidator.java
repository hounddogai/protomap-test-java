package com.acme.finance.credit.collateral.agreement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a regional collateral agreement. */
public record RegionalCollateralAgreementValidator(List<RegionalCollateralAgreementRule> rules) {
    public List<String> validate(RegionalCollateralAgreement item) {
        List<String> problems = new ArrayList<>();
        for (RegionalCollateralAgreementRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RegionalCollateralAgreement item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RegionalCollateralAgreement> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RegionalCollateralAgreement item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
