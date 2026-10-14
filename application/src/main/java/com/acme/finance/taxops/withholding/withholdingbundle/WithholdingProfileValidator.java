package com.acme.finance.taxops.withholding.withholdingbundle;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a withholding profile. */
public record WithholdingProfileValidator(List<WithholdingProfileRule> rules) {
    public List<String> validate(WithholdingProfile item) {
        List<String> problems = new ArrayList<>();
        for (WithholdingProfileRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(WithholdingProfile item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<WithholdingProfile> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (WithholdingProfile item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
