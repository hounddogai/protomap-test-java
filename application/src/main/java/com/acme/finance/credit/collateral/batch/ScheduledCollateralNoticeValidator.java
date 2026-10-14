package com.acme.finance.credit.collateral.batch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a scheduled collateral notice. */
public record ScheduledCollateralNoticeValidator(List<ScheduledCollateralNoticeRule> rules) {
    public List<String> validate(ScheduledCollateralNotice item) {
        List<String> problems = new ArrayList<>();
        for (ScheduledCollateralNoticeRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(ScheduledCollateralNotice item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<ScheduledCollateralNotice> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (ScheduledCollateralNotice item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
