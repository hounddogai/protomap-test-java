package com.acme.finance.leasing.rightofuse.userollup;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a right of use policy. */
public record RightOfUsePolicyValidator(List<RightOfUsePolicyRule> rules) {
    public List<String> validate(RightOfUsePolicy item) {
        List<String> problems = new ArrayList<>();
        for (RightOfUsePolicyRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RightOfUsePolicy item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RightOfUsePolicy> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RightOfUsePolicy item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
