package com.acme.finance.credit.covenant.notice;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a seasonal covenant notice. */
public record SeasonalCovenantNoticeValidator(List<SeasonalCovenantNoticeRule> rules) {
    public List<String> validate(SeasonalCovenantNotice item) {
        List<String> problems = new ArrayList<>();
        for (SeasonalCovenantNoticeRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(SeasonalCovenantNotice item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<SeasonalCovenantNotice> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (SeasonalCovenantNotice item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
