package com.acme.finance.revrec.standaloneprice.estimate;

public record CapStandalonePriceAuditAdjuster(double cap) implements StandalonePriceAuditFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(StandalonePriceAudit item, double value) {
        return Math.min(value, cap);
    }
}
