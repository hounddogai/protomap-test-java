package com.acme.finance.revrec.standaloneprice.pricetarget;

public final class PrimaryStandalonePriceTargets {
    private PrimaryStandalonePriceTargets() {}

    /** Starts a primary standalone price target in status new. */
    public static PrimaryStandalonePriceTarget newPrimaryStandalonePriceTarget(String code, String title) {
        return new PrimaryStandalonePriceTarget(
                code,
                title,
                0,
                0,
                "",
                0,
                0.0,
                0.0,
                PrimaryStandalonePriceTargetStatus.NEW);
    }
}
