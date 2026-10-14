package com.acme.finance.taxops.taxreturn.returnaudit;

import java.util.ArrayList;
import java.util.List;

public record FallbackTaxReturnAuditCreatedAtRangeRule(int min, int max) implements FallbackTaxReturnAuditRule {
    @Override
    public List<String> check(FallbackTaxReturnAudit item) {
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
