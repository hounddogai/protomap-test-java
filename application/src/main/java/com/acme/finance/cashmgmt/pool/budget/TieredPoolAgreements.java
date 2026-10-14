package com.acme.finance.cashmgmt.pool.budget;

public final class TieredPoolAgreements {
    private TieredPoolAgreements() {}

    /** Starts a tiered pool agreement in status requested. */
    public static TieredPoolAgreement newTieredPoolAgreement(String code, String name) {
        return new TieredPoolAgreement(code, name, "", 0.0, "", 0.0, "", 0.0, 0.0, TieredPoolAgreementStatus.REQUESTED);
    }
}
