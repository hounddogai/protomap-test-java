package com.acme.finance.taxops.withholding.estimate;

import java.util.ArrayList;
import java.util.List;

public record WithholdingAuditValueDateRangeRule(int min, int max) implements WithholdingAuditRule {
    @Override
    public List<String> check(WithholdingAudit item) {
        int value = item.getValueDate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("value date %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("value date %s is above %s", value, max));
        }
        return problems;
    }
}
