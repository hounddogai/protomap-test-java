package com.acme.finance.revrec.billing.allocation;

public final class BillingAllocations {
    private BillingAllocations() {}

    /** Starts a billing allocation in status draft. */
    public static BillingAllocation newBillingAllocation(String code, String title) {
        return new BillingAllocation(code, title, "", "", "", "", 0.0, BillingAllocationStatus.DRAFT);
    }
}
