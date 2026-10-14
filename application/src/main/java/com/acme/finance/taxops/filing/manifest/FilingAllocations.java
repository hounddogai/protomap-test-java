package com.acme.finance.taxops.filing.manifest;

public final class FilingAllocations {
    private FilingAllocations() {}

    /** Starts a filing allocation in status new. */
    public static FilingAllocation newFilingAllocation(String code, String title) {
        return new FilingAllocation(code, title, 0.0, 0, 0.0, 0.0, 0.0, 0, 0.0, FilingAllocationStatus.NEW);
    }
}
