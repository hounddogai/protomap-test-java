package com.acme.finance.spendctl.receipt.rollingreceiptquota;

import java.util.ArrayList;
import java.util.List;

public record ReceiptScheduleVersionRangeRule(int min, int max) implements ReceiptScheduleRule {
    @Override
    public List<String> check(ReceiptSchedule item) {
        int value = item.getVersion();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("version %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("version %s is above %s", value, max));
        }
        return problems;
    }
}
