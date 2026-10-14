package com.acme.finance.leasing.rightofuse.metric;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a seasonal right of use audit. */
public record SeasonalRightOfUseAuditValidator(List<SeasonalRightOfUseAuditRule> rules) {
    public List<String> validate(SeasonalRightOfUseAudit item) {
        List<String> problems = new ArrayList<>();
        for (SeasonalRightOfUseAuditRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(SeasonalRightOfUseAudit item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.displayLabel(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<SeasonalRightOfUseAudit> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (SeasonalRightOfUseAudit item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
