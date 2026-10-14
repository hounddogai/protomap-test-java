package com.acme.finance.revrec.standaloneprice.pricewindow;

import java.util.ArrayList;

public final class StrictStandalonePriceVariances {
    private StrictStandalonePriceVariances() {}

    /** Starts a strict standalone price variance in status idle. */
    public static StrictStandalonePriceVariance newStrictStandalonePriceVariance(String code, String name) {
        return new StrictStandalonePriceVariance(
                code,
                name,
                "",
                "",
                0.0,
                new ArrayList<>(),
                StrictStandalonePriceVarianceStatus.IDLE);
    }
}
