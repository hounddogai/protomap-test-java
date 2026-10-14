package com.acme.finance.revrec.standaloneprice.estimate;

public record MinimumStandalonePriceAuditAdjuster(double minimum) implements StandalonePriceAuditFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(StandalonePriceAudit item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
