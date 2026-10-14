package com.acme.finance.credit.collateral.manifest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a capped collateral manifest. */
public record CappedCollateralManifestValidator(List<CappedCollateralManifestRule> rules) {
    public List<String> validate(CappedCollateralManifest item) {
        List<String> problems = new ArrayList<>();
        for (CappedCollateralManifestRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(CappedCollateralManifest item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<CappedCollateralManifest> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (CappedCollateralManifest item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
