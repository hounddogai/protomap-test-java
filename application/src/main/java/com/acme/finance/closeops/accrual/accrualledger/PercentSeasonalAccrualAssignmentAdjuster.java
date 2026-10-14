package com.acme.finance.closeops.accrual.accrualledger;

public record PercentSeasonalAccrualAssignmentAdjuster(double percent) implements SeasonalAccrualAssignmentModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SeasonalAccrualAssignment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
