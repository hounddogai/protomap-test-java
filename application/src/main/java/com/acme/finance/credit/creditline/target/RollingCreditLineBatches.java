package com.acme.finance.credit.creditline.target;

public final class RollingCreditLineBatches {
    private RollingCreditLineBatches() {}

    /** Starts a rolling credit line batch in status draft. */
    public static RollingCreditLineBatch newRollingCreditLineBatch(String code, String label) {
        return new RollingCreditLineBatch(code, label, false, 0.0, 0.0, "", "", "", RollingCreditLineBatchStatus.DRAFT);
    }
}
