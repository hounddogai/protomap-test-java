package com.acme.finance.taxops.nexus.nexusdigest;

public final class NexusAudits {
    private NexusAudits() {}

    /** Starts a nexus audit in status idle. */
    public static NexusAudit newNexusAudit(String code, String label) {
        return new NexusAudit(code, label, "", 0.0, 0, "", false, 0, NexusAuditStatus.IDLE);
    }
}
