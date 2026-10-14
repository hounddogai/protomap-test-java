package com.acme.finance.taxops.withholding.profile;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a strict withholding profile. */
public record StrictWithholdingProfileValidator(List<StrictWithholdingProfileRule> rules) {
    public List<String> validate(StrictWithholdingProfile item) {
        List<String> problems = new ArrayList<>();
        for (StrictWithholdingProfileRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(StrictWithholdingProfile item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<StrictWithholdingProfile> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (StrictWithholdingProfile item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
