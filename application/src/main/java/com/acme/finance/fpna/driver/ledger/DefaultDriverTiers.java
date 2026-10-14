package com.acme.finance.fpna.driver.ledger;

public final class DefaultDriverTiers {
    private DefaultDriverTiers() {}

    /** Starts a default driver tier in status proposed. */
    public static DefaultDriverTier newDefaultDriverTier(String code, String label) {
        return new DefaultDriverTier(code, label, 0, "", 0, 0, DefaultDriverTierStatus.PROPOSED);
    }
}
