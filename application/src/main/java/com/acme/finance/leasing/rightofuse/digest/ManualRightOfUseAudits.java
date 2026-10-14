package com.acme.finance.leasing.rightofuse.digest;

public final class ManualRightOfUseAudits {
    private ManualRightOfUseAudits() {}

    /** Starts a manual right of use audit in status planned. */
    public static ManualRightOfUseAudit newManualRightOfUseAudit(String code, String label) {
        return new ManualRightOfUseAudit(code, label, 0, "", 0, ManualRightOfUseAuditStatus.PLANNED);
    }
}
