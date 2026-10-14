package com.acme.finance.leasing.rightofuse.usetier;

public final class RightOfUseClaims {
    private RightOfUseClaims() {}

    /** Starts a right of use claim in status open. */
    public static RightOfUseClaim newRightOfUseClaim(String code, String title) {
        return new RightOfUseClaim(code, title, 0, 0.0, "", "", 0, RightOfUseClaimStatus.OPEN);
    }
}
