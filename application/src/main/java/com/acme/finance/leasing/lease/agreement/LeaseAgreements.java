package com.acme.finance.leasing.lease.agreement;

public final class LeaseAgreements {
    private LeaseAgreements() {}

    /** Starts a lease agreement in status idle. */
    public static LeaseAgreement newLeaseAgreement(String code, String name) {
        return new LeaseAgreement(code, name, 0, 0, "", LeaseAgreementStatus.IDLE);
    }
}
