package com.acme.finance.investor.allocation.window;

public final class AllocationTemplates {
    private AllocationTemplates() {}

    /** Starts a allocation template in status created. */
    public static AllocationTemplate newAllocationTemplate(String code, String title) {
        return new AllocationTemplate(code, title, "", "", "", 0, AllocationTemplateStatus.CREATED);
    }
}
