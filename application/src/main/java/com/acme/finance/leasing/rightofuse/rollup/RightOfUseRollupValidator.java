package com.acme.finance.leasing.rightofuse.rollup;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a right of use rollup. */
public record RightOfUseRollupValidator(List<RightOfUseRollupRule> rules) {
    public List<String> validate(RightOfUseRollup item) {
        List<String> problems = new ArrayList<>();
        for (RightOfUseRollupRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RightOfUseRollup item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RightOfUseRollup> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RightOfUseRollup item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
