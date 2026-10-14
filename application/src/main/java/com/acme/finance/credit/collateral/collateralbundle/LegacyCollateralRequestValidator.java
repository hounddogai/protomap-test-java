package com.acme.finance.credit.collateral.collateralbundle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a legacy collateral request. */
public record LegacyCollateralRequestValidator(List<LegacyCollateralRequestRule> rules) {
    public List<String> validate(LegacyCollateralRequest item) {
        List<String> problems = new ArrayList<>();
        for (LegacyCollateralRequestRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LegacyCollateralRequest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LegacyCollateralRequest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LegacyCollateralRequest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
