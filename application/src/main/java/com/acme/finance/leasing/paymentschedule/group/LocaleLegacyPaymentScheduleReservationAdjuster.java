package com.acme.finance.leasing.paymentschedule.group;

import java.util.Map;

public record LocaleLegacyPaymentScheduleReservationAdjuster(
        Map<String, Double> factors) implements LegacyPaymentScheduleReservationStep {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(LegacyPaymentScheduleReservation item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
