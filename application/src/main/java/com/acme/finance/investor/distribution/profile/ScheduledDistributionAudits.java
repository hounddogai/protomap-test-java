package com.acme.finance.investor.distribution.profile;

public final class ScheduledDistributionAudits {
    private ScheduledDistributionAudits() {}

    /** Starts a scheduled distribution audit in status planned. */
    public static ScheduledDistributionAudit newScheduledDistributionAudit(String code, String label) {
        return new ScheduledDistributionAudit(
                code,
                label,
                0.0,
                0,
                0,
                "",
                0,
                false,
                0,
                "",
                "",
                ScheduledDistributionAuditStatus.PLANNED);
    }
}
