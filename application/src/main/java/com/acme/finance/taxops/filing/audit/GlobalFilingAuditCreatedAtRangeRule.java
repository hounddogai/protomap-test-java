package com.acme.finance.taxops.filing.audit;

import java.util.ArrayList;
import java.util.List;

public record GlobalFilingAuditCreatedAtRangeRule(int min, int max) implements GlobalFilingAuditRule {
    @Override
    public List<String> check(GlobalFilingAudit item) {
        int value = item.getCreatedAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("created at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("created at %s is above %s", value, max));
        }
        return problems;
    }
}
