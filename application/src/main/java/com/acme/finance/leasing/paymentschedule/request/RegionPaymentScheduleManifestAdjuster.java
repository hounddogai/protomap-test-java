package com.acme.finance.leasing.paymentschedule.request;

import java.util.Map;

public record RegionPaymentScheduleManifestAdjuster(
        Map<String, Double> factors) implements PaymentScheduleManifestModifier {
    @Override
    public String describe() {
        return "by region";
    }

    @Override
    public double adjust(PaymentScheduleManifest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
