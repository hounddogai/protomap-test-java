package com.acme.finance.leasing.amortization.cycle;

public record AmortizationReservationBudgetOffsetAdjuster(double weight) implements AmortizationReservationAdjuster {
    @Override
    public String describe() {
        return String.format("plus budget times %s", weight);
    }

    @Override
    public double adjust(AmortizationReservation item, double value) {
        return value + item.getBudget() * weight;
    }
}
