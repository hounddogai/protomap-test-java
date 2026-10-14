package com.acme.finance.spendctl.receipt.quota;

import java.util.ArrayList;
import java.util.List;

public record PrimaryReceiptManifestMaximumRangeRule(double min, double max) implements PrimaryReceiptManifestRule {
    @Override
    public List<String> check(PrimaryReceiptManifest item) {
        double value = item.getMaximum();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("maximum %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("maximum %s is above %s", value, max));
        }
        return problems;
    }
}
