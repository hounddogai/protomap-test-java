package com.acme.finance.revrec.standaloneprice.preference;

import java.util.ArrayList;

public final class StandalonePriceSummaries {
    private StandalonePriceSummaries() {}

    /** Starts a standalone price summary in status proposed. */
    public static StandalonePriceSummary newStandalonePriceSummary(String code, String name) {
        return new StandalonePriceSummary(code, name, 0, new ArrayList<>(), 0, StandalonePriceSummaryStatus.PROPOSED);
    }
}
