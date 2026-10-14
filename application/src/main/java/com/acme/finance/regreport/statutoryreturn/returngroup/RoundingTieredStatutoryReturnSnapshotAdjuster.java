package com.acme.finance.regreport.statutoryreturn.returngroup;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTieredStatutoryReturnSnapshotAdjuster(double step) implements TieredStatutoryReturnSnapshotStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TieredStatutoryReturnSnapshot item, double value) {
        return Numbers.roundTo(value, step);
    }
}
