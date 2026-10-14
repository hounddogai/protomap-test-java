package com.acme.finance.leasing.rightofuse.manifest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a right of use notice. */
public record RightOfUseNoticeValidator(List<RightOfUseNoticeRule> rules) {
    public List<String> validate(RightOfUseNotice item) {
        List<String> problems = new ArrayList<>();
        for (RightOfUseNoticeRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(RightOfUseNotice item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<RightOfUseNotice> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (RightOfUseNotice item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
