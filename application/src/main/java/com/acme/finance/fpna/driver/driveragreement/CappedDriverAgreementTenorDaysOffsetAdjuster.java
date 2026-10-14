package com.acme.finance.fpna.driver.driveragreement;

public record CappedDriverAgreementTenorDaysOffsetAdjuster(double weight) implements CappedDriverAgreementAdjuster {
    @Override
    public String describe() {
        return String.format("plus tenor days times %s", weight);
    }

    @Override
    public double adjust(CappedDriverAgreement item, double value) {
        return value + (double) item.getTenorDays() * weight;
    }
}
