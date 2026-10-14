package com.acme.finance.closeops.accrual.slot;

import java.util.ArrayList;
import java.util.List;

public record PendingAccrualManifestMinimumRangeRule(double min, double max) implements PendingAccrualManifestRule {
    @Override
    public List<String> check(PendingAccrualManifest item) {
        double value = item.getMinimum();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("minimum %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("minimum %s is above %s", value, max));
        }
        return problems;
    }
}
