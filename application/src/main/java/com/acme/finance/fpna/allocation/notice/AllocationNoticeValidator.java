package com.acme.finance.fpna.allocation.notice;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a allocation notice. */
public record AllocationNoticeValidator(List<AllocationNoticeRule> rules) {
    public List<String> validate(AllocationNotice item) {
        List<String> problems = new ArrayList<>();
        for (AllocationNoticeRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(AllocationNotice item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<AllocationNotice> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (AllocationNotice item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
