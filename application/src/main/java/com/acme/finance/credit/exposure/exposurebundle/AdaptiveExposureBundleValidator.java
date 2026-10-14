package com.acme.finance.credit.exposure.exposurebundle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a adaptive exposure bundle. */
public record AdaptiveExposureBundleValidator(List<AdaptiveExposureBundleRule> rules) {
    public List<String> validate(AdaptiveExposureBundle item) {
        List<String> problems = new ArrayList<>();
        for (AdaptiveExposureBundleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AdaptiveExposureBundle item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AdaptiveExposureBundle> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AdaptiveExposureBundle item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
