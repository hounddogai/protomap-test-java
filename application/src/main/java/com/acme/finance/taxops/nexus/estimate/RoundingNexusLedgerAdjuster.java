package com.acme.finance.taxops.nexus.estimate;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingNexusLedgerAdjuster(double step) implements NexusLedgerFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(NexusLedger item, double value) {
        return Numbers.roundTo(value, step);
    }
}
