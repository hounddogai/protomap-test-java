package com.acme.finance.leasing.rightofuse.proposal;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a right of use rule. */
public record RightOfUseRuleValidator(List<RightOfUseRuleRule> rules) {
    public List<String> validate(RightOfUseRule item) {
        List<String> problems = new ArrayList<>();
        for (RightOfUseRuleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RightOfUseRule item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RightOfUseRule> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RightOfUseRule item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
