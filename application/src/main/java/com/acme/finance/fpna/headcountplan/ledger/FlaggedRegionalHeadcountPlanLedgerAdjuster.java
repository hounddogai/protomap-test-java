package com.acme.finance.fpna.headcountplan.ledger;

import com.acme.finance.kit.flags.Registry;

public record FlaggedRegionalHeadcountPlanLedgerAdjuster(
        Registry flags,
        String flag,
        double percent) implements RegionalHeadcountPlanLedgerAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(RegionalHeadcountPlanLedger item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
