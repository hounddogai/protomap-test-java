package com.acme.finance.leasing.rightofuse.rollup;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a lenient right of use tier. */
public record LenientRightOfUseTierValidator(List<LenientRightOfUseTierRule> rules) {
    public List<String> validate(LenientRightOfUseTier item) {
        List<String> problems = new ArrayList<>();
        for (LenientRightOfUseTierRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LenientRightOfUseTier item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LenientRightOfUseTier> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LenientRightOfUseTier item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
