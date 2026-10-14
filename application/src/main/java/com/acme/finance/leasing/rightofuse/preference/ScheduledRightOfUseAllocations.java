package com.acme.finance.leasing.rightofuse.preference;

import java.util.ArrayList;

public final class ScheduledRightOfUseAllocations {
    private ScheduledRightOfUseAllocations() {}

    /** Starts a scheduled right of use allocation in status planned. */
    public static ScheduledRightOfUseAllocation newScheduledRightOfUseAllocation(String code, String title) {
        return new ScheduledRightOfUseAllocation(
                code,
                title,
                0,
                new ArrayList<>(),
                0,
                0,
                ScheduledRightOfUseAllocationStatus.PLANNED);
    }
}
