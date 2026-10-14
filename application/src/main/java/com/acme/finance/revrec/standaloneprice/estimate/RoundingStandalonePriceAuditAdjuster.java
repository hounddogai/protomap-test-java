package com.acme.finance.revrec.standaloneprice.estimate;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingStandalonePriceAuditAdjuster(double step) implements StandalonePriceAuditFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(StandalonePriceAudit item, double value) {
        return Numbers.roundTo(value, step);
    }
}
