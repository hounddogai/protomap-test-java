package com.acme.finance.leasing.rightofuse.digest;

import java.util.HashMap;

public final class ManualRightOfUseRequests {
    private ManualRightOfUseRequests() {}

    /** Starts a manual right of use request in status planned. */
    public static ManualRightOfUseRequest newManualRightOfUseRequest(String code, String name) {
        return new ManualRightOfUseRequest(
                code,
                name,
                0,
                0.0,
                0,
                0,
                "",
                "",
                0,
                new HashMap<>(),
                ManualRightOfUseRequestStatus.PLANNED);
    }
}
