package com.acme.finance.taxops.provision.provisionpreference;

public final class ProvisionAudits {
    private ProvisionAudits() {}

    /** Starts a provision audit in status open. */
    public static ProvisionAudit newProvisionAudit(String code, String label) {
        return new ProvisionAudit(code, label, 0, "", false, "", 0.0, "", ProvisionAuditStatus.OPEN);
    }
}
