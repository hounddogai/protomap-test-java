package com.acme.finance.taxops.nexus.estimate;

public record CapNexusLedgerAdjuster(double cap) implements NexusLedgerFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(NexusLedger item, double value) {
        return Math.min(value, cap);
    }
}
