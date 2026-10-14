package com.acme.finance.leasing.rightofuse.metric;

public final class SeasonalRightOfUseAudits {
    private SeasonalRightOfUseAudits() {}

    /** Starts a seasonal right of use audit in status draft. */
    public static SeasonalRightOfUseAudit newSeasonalRightOfUseAudit(String code, String label) {
        return new SeasonalRightOfUseAudit(code, label, 0.0, 0.0, 0.0, "", "", SeasonalRightOfUseAuditStatus.DRAFT);
    }
}
