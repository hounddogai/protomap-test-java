package com.acme.finance.investor.allocation.proposal;

public final class AllocationPreferences {
    private AllocationPreferences() {}

    /** Starts a allocation preference in status draft. */
    public static AllocationPreference newAllocationPreference(String code, String title) {
        return new AllocationPreference(code, title, 0.0, "", "", AllocationPreferenceStatus.DRAFT);
    }
}
