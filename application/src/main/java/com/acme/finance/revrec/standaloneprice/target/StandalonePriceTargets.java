package com.acme.finance.revrec.standaloneprice.target;

public final class StandalonePriceTargets {
    private StandalonePriceTargets() {}

    /** Starts a standalone price target in status created. */
    public static StandalonePriceTarget newStandalonePriceTarget(String code, String title) {
        return new StandalonePriceTarget(
                code,
                title,
                0,
                "",
                0.0,
                0,
                0,
                0.0,
                0.0,
                "",
                0.0,
                StandalonePriceTargetStatus.CREATED);
    }
}
