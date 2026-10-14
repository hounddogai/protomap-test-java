package com.acme.finance.taxops.nexus.estimate;

import com.acme.finance.kit.flags.Registry;

public record FlaggedNexusLedgerAdjuster(Registry flags, String flag, double percent) implements NexusLedgerFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(NexusLedger item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
