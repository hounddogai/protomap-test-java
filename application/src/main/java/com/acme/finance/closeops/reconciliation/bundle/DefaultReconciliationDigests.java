package com.acme.finance.closeops.reconciliation.bundle;

public final class DefaultReconciliationDigests {
    private DefaultReconciliationDigests() {}

    /** Starts a default reconciliation digest in status open. */
    public static DefaultReconciliationDigest newDefaultReconciliationDigest(String code, String title) {
        return new DefaultReconciliationDigest(
                code,
                title,
                "",
                0,
                "",
                "",
                0,
                "",
                false,
                "",
                0,
                DefaultReconciliationDigestStatus.OPEN);
    }
}
