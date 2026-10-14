package com.acme.finance.leasing.paymentschedule.schedulerequest;

public record TieredPaymentScheduleRollupApprovalLimitOffsetAdjuster(
        double weight) implements TieredPaymentScheduleRollupAdjuster {
    @Override
    public String describe() {
        return String.format("plus approval limit times %s", weight);
    }

    @Override
    public double adjust(TieredPaymentScheduleRollup item, double value) {
        return value + item.getApprovalLimit() * weight;
    }
}
