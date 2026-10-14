package com.acme.finance.fpna.allocation.preference;

public final class AllocationPreferences {
    private AllocationPreferences() {}

    /** Starts a allocation preference in status idle. */
    public static AllocationPreference newAllocationPreference(String code, String label) {
        return new AllocationPreference(code, label, 0.0, "", 0.0, "", 0, 0, "", 0.0, AllocationPreferenceStatus.IDLE);
    }
}
