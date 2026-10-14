package com.acme.finance.taxops.nexus.estimate;

public record MinimumNexusLedgerAdjuster(double minimum) implements NexusLedgerFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(NexusLedger item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
