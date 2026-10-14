package com.acme.finance.revrec.contract.review;

public final class LenientContractGroups {
    private LenientContractGroups() {}

    /** Starts a lenient contract group in status open. */
    public static LenientContractGroup newLenientContractGroup(String code, String title) {
        return new LenientContractGroup(code, title, 0, false, "", "", "", 0, LenientContractGroupStatus.OPEN);
    }
}
