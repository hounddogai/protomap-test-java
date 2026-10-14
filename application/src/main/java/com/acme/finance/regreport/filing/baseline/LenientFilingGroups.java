package com.acme.finance.regreport.filing.baseline;

public final class LenientFilingGroups {
    private LenientFilingGroups() {}

    /** Starts a lenient filing group in status proposed. */
    public static LenientFilingGroup newLenientFilingGroup(String code, String title) {
        return new LenientFilingGroup(code, title, 0, 0, 0.0, "", LenientFilingGroupStatus.PROPOSED);
    }
}
