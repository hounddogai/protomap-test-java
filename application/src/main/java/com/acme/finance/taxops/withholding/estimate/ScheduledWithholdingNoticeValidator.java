package com.acme.finance.taxops.withholding.estimate;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a scheduled withholding notice. */
public record ScheduledWithholdingNoticeValidator(List<ScheduledWithholdingNoticeRule> rules) {
    public List<String> validate(ScheduledWithholdingNotice item) {
        List<String> problems = new ArrayList<>();
        for (ScheduledWithholdingNoticeRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ScheduledWithholdingNotice item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ScheduledWithholdingNotice> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ScheduledWithholdingNotice item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
