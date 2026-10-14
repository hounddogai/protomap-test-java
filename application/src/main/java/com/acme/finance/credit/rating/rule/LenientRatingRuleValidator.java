package com.acme.finance.credit.rating.rule;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a lenient rating rule. */
public record LenientRatingRuleValidator(List<LenientRatingRuleRule> rules) {
    public List<String> validate(LenientRatingRule item) {
        List<String> problems = new ArrayList<>();
        for (LenientRatingRuleRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LenientRatingRule item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LenientRatingRule> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LenientRatingRule item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
