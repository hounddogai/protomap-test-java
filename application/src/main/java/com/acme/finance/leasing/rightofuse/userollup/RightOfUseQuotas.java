package com.acme.finance.leasing.rightofuse.userollup;

import java.util.ArrayList;

public final class RightOfUseQuotas {
    private RightOfUseQuotas() {}

    /** Starts a right of use quota in status planned. */
    public static RightOfUseQuota newRightOfUseQuota(String code, String title) {
        return new RightOfUseQuota(code, title, 0, 0, "", 0.0, new ArrayList<>(), RightOfUseQuotaStatus.PLANNED);
    }
}
