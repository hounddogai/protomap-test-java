package com.acme.finance.regreport.statutoryreturn.entry;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingStatutoryReturnClaimAdjuster(double step) implements StatutoryReturnClaimFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(StatutoryReturnClaim item, double value) {
        return Numbers.roundTo(value, step);
    }
}
