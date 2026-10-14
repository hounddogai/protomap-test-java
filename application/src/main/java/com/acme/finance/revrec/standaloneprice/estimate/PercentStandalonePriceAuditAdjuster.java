package com.acme.finance.revrec.standaloneprice.estimate;

public record PercentStandalonePriceAuditAdjuster(double percent) implements StandalonePriceAuditFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(StandalonePriceAudit item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
