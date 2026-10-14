package com.acme.finance.investor.commitment.proposal;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a lenient commitment bundle. */
public record LenientCommitmentBundleValidator(List<LenientCommitmentBundleRule> rules) {
    public List<String> validate(LenientCommitmentBundle item) {
        List<String> problems = new ArrayList<>();
        for (LenientCommitmentBundleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LenientCommitmentBundle item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LenientCommitmentBundle> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LenientCommitmentBundle item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
