package com.acme.finance.credit.collateral.target;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a seasonal collateral score. */
public record SeasonalCollateralScoreValidator(List<SeasonalCollateralScoreRule> rules) {
    public List<String> validate(SeasonalCollateralScore item) {
        List<String> problems = new ArrayList<>();
        for (SeasonalCollateralScoreRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(SeasonalCollateralScore item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<SeasonalCollateralScore> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (SeasonalCollateralScore item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
