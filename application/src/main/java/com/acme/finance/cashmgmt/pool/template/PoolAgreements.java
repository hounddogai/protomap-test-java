package com.acme.finance.cashmgmt.pool.template;

public final class PoolAgreements {
    private PoolAgreements() {}

    /** Starts a pool agreement in status planned. */
    public static PoolAgreement newPoolAgreement(String code, String title) {
        return new PoolAgreement(code, title, "", 0.0, "", 0.0, PoolAgreementStatus.PLANNED);
    }
}
