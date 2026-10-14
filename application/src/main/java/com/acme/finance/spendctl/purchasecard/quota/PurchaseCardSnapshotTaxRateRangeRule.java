package com.acme.finance.spendctl.purchasecard.quota;

import java.util.ArrayList;
import java.util.List;

public record PurchaseCardSnapshotTaxRateRangeRule(double min, double max) implements PurchaseCardSnapshotRule {
    @Override
    public List<String> check(PurchaseCardSnapshot item) {
        double value = item.getTaxRate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("tax rate %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("tax rate %s is above %s", value, max));
        }
        return problems;
    }
}
