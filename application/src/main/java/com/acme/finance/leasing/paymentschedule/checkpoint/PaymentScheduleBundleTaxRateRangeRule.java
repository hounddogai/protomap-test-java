package com.acme.finance.leasing.paymentschedule.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record PaymentScheduleBundleTaxRateRangeRule(double min, double max) implements PaymentScheduleBundleRule {
    @Override
    public List<String> check(PaymentScheduleBundle item) {
        double value = item.getTaxRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("tax rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
