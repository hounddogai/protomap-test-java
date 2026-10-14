package com.acme.finance.revrec.standaloneprice.digest;

public final class StandalonePriceDigests {
    private StandalonePriceDigests() {}

    /** Starts a standalone price digest in status draft. */
    public static StandalonePriceDigest newStandalonePriceDigest(String code, String name) {
        return new StandalonePriceDigest(code, name, 0, 0, 0, 0.0, 0, 0.0, 0, StandalonePriceDigestStatus.DRAFT);
    }
}
