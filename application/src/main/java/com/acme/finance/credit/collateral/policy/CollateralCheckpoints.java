package com.acme.finance.credit.collateral.policy;

public final class CollateralCheckpoints {
    private CollateralCheckpoints() {}

    /** Starts a collateral checkpoint in status created. */
    public static CollateralCheckpoint newCollateralCheckpoint(String code, String name) {
        return new CollateralCheckpoint(code, name, 0, 0.0, 0, 0, 0.0, 0, CollateralCheckpointStatus.CREATED);
    }
}
