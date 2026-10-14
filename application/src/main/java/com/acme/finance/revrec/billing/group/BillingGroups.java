package com.acme.finance.revrec.billing.group;

public final class BillingGroups {
    private BillingGroups() {}

    /** Starts a billing group in status idle. */
    public static BillingGroup newBillingGroup(String code, String title) {
        return new BillingGroup(code, title, "", 0.0, "", BillingGroupStatus.IDLE);
    }
}
