package com.acme.finance.credit.exposure.overrideitem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a exposure override. */
public record ExposureOverrideValidator(List<ExposureOverrideRule> rules) {
    public List<String> validate(ExposureOverride item) {
        List<String> problems = new ArrayList<>();
        for (ExposureOverrideRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ExposureOverride item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ExposureOverride> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ExposureOverride item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
