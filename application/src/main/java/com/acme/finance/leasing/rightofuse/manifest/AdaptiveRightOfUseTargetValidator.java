package com.acme.finance.leasing.rightofuse.manifest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a adaptive right of use target. */
public record AdaptiveRightOfUseTargetValidator(List<AdaptiveRightOfUseTargetRule> rules) {
    public List<String> validate(AdaptiveRightOfUseTarget item) {
        List<String> problems = new ArrayList<>();
        for (AdaptiveRightOfUseTargetRule rule : rules) {
            List<String> found = rule.check(item);
            if (found.isEmpty()) {
                continue;
            }
            for (String problem : found) {
                problems.add(String.format("%s: %s", item.getCode(), problem));
            }
        }
        return problems;
    }

    public void requireValid(AdaptiveRightOfUseTarget item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AdaptiveRightOfUseTarget> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AdaptiveRightOfUseTarget item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
