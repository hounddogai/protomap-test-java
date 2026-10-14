package com.acme.finance.leasing.paymentschedule.manifest;

import java.util.Map;

public record LabelFallbackPaymentScheduleManifestAdjuster(
        Map<String, Double> factors) implements FallbackPaymentScheduleManifestModifier {
    @Override
    public String describe() {
        return "by label";
    }

    @Override
    public double adjust(FallbackPaymentScheduleManifest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
