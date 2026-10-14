package com.acme.finance.revrec.standaloneprice.score;

public final class StandalonePricePolicies {
    private StandalonePricePolicies() {}

    /** Starts a standalone price policy in status draft. */
    public static StandalonePricePolicy newStandalonePricePolicy(String code, String name) {
        return new StandalonePricePolicy(code, name, 0, "", 0, StandalonePricePolicyStatus.DRAFT);
    }
}
