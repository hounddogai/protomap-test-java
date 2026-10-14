package com.acme.finance.revrec.deferral.adjustment;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a default deferral segment. */
public record DefaultDeferralSegmentValidator(List<DefaultDeferralSegmentRule> rules) {
    public List<String> validate(DefaultDeferralSegment item) {
        List<String> problems = new ArrayList<>();
        for (DefaultDeferralSegmentRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(DefaultDeferralSegment item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<DefaultDeferralSegment> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (DefaultDeferralSegment item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
