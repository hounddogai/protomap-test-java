package com.acme.finance.taxops.provision.summary;

public final class GlobalProvisionBaselines {
    private GlobalProvisionBaselines() {}

    /** Starts a global provision baseline in status open. */
    public static GlobalProvisionBaseline newGlobalProvisionBaseline(String code, String title) {
        return new GlobalProvisionBaseline(
                code,
                title,
                false,
                "",
                "",
                0,
                0.0,
                "",
                "",
                0.0,
                GlobalProvisionBaselineStatus.OPEN);
    }
}
