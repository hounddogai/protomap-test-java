package com.acme.finance.investor.fund.fundsnapshot;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Runs every rule of a fund audit. */
public record FundAuditValidator(List<FundAuditRule> rules) {
    public List<String> validate(FundAudit item) {
        List<String> problems = new ArrayList<>();
        for (FundAuditRule rule : rules) {
            for (String problem : rule.check(item)) {
                problems.add(problem);
            }
        }
        return problems;
    }

    public void requireValid(FundAudit item) {
        List<String> problems = validate(item);
        if (!problems.isEmpty()) {
            throw new IllegalStateException(String.format("%s is invalid: %s", item.label(), String.join("; ", problems)));
        }
    }

    public Map<String, List<String>> validateAll(List<FundAudit> items) {
        Map<String, List<String>> report = new HashMap<>();
        for (FundAudit item : items) {
            List<String> problems = validate(item);
            if (!problems.isEmpty()) {
                report.put(item.getCode(), problems);
            }
        }
        return report;
    }
}
