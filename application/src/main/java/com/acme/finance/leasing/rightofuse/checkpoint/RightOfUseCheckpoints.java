package com.acme.finance.leasing.rightofuse.checkpoint;

import java.util.ArrayList;

public final class RightOfUseCheckpoints {
    private RightOfUseCheckpoints() {}

    /** Starts a right of use checkpoint in status proposed. */
    public static RightOfUseCheckpoint newRightOfUseCheckpoint(String code, String label) {
        return new RightOfUseCheckpoint(
                code,
                label,
                "",
                new ArrayList<>(),
                false,
                0.0,
                0.0,
                RightOfUseCheckpointStatus.PROPOSED);
    }
}
