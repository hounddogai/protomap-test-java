package com.acme.finance.cashmgmt.cashposition.reservation;

import java.util.ArrayList;

public final class LegacyCashPositionQuotas {
    private LegacyCashPositionQuotas() {}

    /** Starts a legacy cash position quota in status planned. */
    public static LegacyCashPositionQuota newLegacyCashPositionQuota(String code, String name) {
        return new LegacyCashPositionQuota(
                code,
                name,
                "",
                "",
                new ArrayList<>(),
                0.0,
                "",
                LegacyCashPositionQuotaStatus.PLANNED);
    }
}
