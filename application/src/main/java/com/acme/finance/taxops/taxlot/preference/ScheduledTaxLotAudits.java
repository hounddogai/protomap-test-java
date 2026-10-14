package com.acme.finance.taxops.taxlot.preference;

import java.util.ArrayList;

public final class ScheduledTaxLotAudits {
    private ScheduledTaxLotAudits() {}

    /** Starts a scheduled tax lot audit in status open. */
    public static ScheduledTaxLotAudit newScheduledTaxLotAudit(String code, String title) {
        return new ScheduledTaxLotAudit(
                code,
                title,
                0.0,
                0.0,
                0,
                false,
                new ArrayList<>(),
                "",
                "",
                "",
                "",
                ScheduledTaxLotAuditStatus.OPEN);
    }
}
