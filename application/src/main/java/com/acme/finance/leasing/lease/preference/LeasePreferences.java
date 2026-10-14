package com.acme.finance.leasing.lease.preference;

public final class LeasePreferences {
    private LeasePreferences() {}

    /** Starts a lease preference in status created. */
    public static LeasePreference newLeasePreference(String code, String label) {
        return new LeasePreference(code, label, "", "", 0, LeasePreferenceStatus.CREATED);
    }
}
