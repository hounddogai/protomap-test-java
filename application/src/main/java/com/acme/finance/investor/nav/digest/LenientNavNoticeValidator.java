package com.acme.finance.investor.nav.digest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a lenient nav notice. */
public record LenientNavNoticeValidator(List<LenientNavNoticeRule> rules) {
    public List<String> validate(LenientNavNotice item) {
        List<String> problems = new ArrayList<>();
        for (LenientNavNoticeRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(LenientNavNotice item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<LenientNavNotice> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (LenientNavNotice item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
