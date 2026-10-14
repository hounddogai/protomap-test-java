package com.acme.finance.closeops.accrual.slot;

import java.util.ArrayList;
import java.util.List;

public record PendingAccrualManifestMarginRangeRule(double min, double max) implements PendingAccrualManifestRule {
    @Override
    public List<String> check(PendingAccrualManifest item) {
        double value = item.getMargin();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("margin %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("margin %s is above %s", value, max));
        }
        return problems;
    }
}
