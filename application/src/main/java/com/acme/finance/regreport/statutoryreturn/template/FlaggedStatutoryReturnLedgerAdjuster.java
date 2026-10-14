package com.acme.finance.regreport.statutoryreturn.template;

import com.acme.finance.kit.flags.Registry;

public record FlaggedStatutoryReturnLedgerAdjuster(
        Registry flags,
        String flag,
        double percent) implements StatutoryReturnLedgerModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(StatutoryReturnLedger item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
