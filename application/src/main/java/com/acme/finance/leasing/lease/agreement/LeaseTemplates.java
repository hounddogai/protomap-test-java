package com.acme.finance.leasing.lease.agreement;

public final class LeaseTemplates {
    private LeaseTemplates() {}

    /** Starts a lease template in status proposed. */
    public static LeaseTemplate newLeaseTemplate(String code, String name) {
        return new LeaseTemplate(code, name, false, 0.0, "", "", 0.0, 0.0, 0, 0.0, 0, LeaseTemplateStatus.PROPOSED);
    }
}
