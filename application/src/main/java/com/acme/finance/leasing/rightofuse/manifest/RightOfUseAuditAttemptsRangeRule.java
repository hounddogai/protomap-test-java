package com.acme.finance.leasing.rightofuse.manifest;

import java.util.ArrayList;
import java.util.List;

public record RightOfUseAuditAttemptsRangeRule(int min, int max) implements RightOfUseAuditRule {
    @Override
    public List<String> check(RightOfUseAudit item) {
        int value = item.getAttempts();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("attempts %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("attempts %s is above %s", value, max));
        }
        return problems;
    }
}
