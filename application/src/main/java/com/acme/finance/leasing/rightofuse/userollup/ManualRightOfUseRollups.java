package com.acme.finance.leasing.rightofuse.userollup;

public final class ManualRightOfUseRollups {
    private ManualRightOfUseRollups() {}

    /** Starts a manual right of use rollup in status created. */
    public static ManualRightOfUseRollup newManualRightOfUseRollup(String code, String name) {
        return new ManualRightOfUseRollup(
                code,
                name,
                0,
                0.0,
                "",
                "",
                0.0,
                0.0,
                0.0,
                ManualRightOfUseRollupStatus.CREATED);
    }
}
