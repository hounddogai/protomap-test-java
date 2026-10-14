package com.acme.finance.leasing.paymentschedule.score;

import java.util.ArrayList;
import java.util.List;

public record PaymentScheduleEntryTaxRateRangeRule(double min, double max) implements PaymentScheduleEntryRule {
    @Override
    public List<String> check(PaymentScheduleEntry item) {
        double value = item.getTaxRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("tax rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
