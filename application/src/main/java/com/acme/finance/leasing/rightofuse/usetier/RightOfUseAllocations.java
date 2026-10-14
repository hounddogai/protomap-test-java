package com.acme.finance.leasing.rightofuse.usetier;

import java.util.HashMap;

public final class RightOfUseAllocations {
    private RightOfUseAllocations() {}

    /** Starts a right of use allocation in status draft. */
    public static RightOfUseAllocation newRightOfUseAllocation(String code, String title) {
        return new RightOfUseAllocation(code, title, new HashMap<>(), false, 0.0, RightOfUseAllocationStatus.DRAFT);
    }
}
