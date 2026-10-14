package com.acme.finance.credit.creditline.linegroup;

public final class LenientCreditLineGroups {
    private LenientCreditLineGroups() {}

    /** Starts a lenient credit line group in status open. */
    public static LenientCreditLineGroup newLenientCreditLineGroup(String code, String name) {
        return new LenientCreditLineGroup(
                code,
                name,
                "",
                false,
                "",
                "",
                "",
                0,
                0,
                "",
                0.0,
                LenientCreditLineGroupStatus.OPEN);
    }
}
