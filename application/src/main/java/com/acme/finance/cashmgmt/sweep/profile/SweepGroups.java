package com.acme.finance.cashmgmt.sweep.profile;

public final class SweepGroups {
    private SweepGroups() {}

    /** Starts a sweep group in status planned. */
    public static SweepGroup newSweepGroup(String code, String title) {
        return new SweepGroup(code, title, 0.0, 0, 0, "", 0, 0, 0.0, "", 0.0, SweepGroupStatus.PLANNED);
    }
}
