package com.acme.finance.credit.creditline.linegroup;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a lenient credit line group. */
public record LenientCreditLineGroupValidator(List<LenientCreditLineGroupRule> rules) {
    public List<String> validate(LenientCreditLineGroup item) {
        List<String> problems = new ArrayList<>();
        for (LenientCreditLineGroupRule rule : rules) {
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

    public void requireValid(LenientCreditLineGroup item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LenientCreditLineGroup> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LenientCreditLineGroup item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
