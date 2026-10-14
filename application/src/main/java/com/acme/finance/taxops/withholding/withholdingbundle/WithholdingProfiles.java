package com.acme.finance.taxops.withholding.withholdingbundle;

public final class WithholdingProfiles {
    private WithholdingProfiles() {}

    /** Starts a withholding profile in status planned. */
    public static WithholdingProfile newWithholdingProfile(String code, String title) {
        return new WithholdingProfile(code, title, 0.0, 0.0, "", 0, 0, 0, "", 0, "", WithholdingProfileStatus.PLANNED);
    }
}
