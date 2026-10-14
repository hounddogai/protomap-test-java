package com.acme.finance.taxops.withholding.profile;

import java.util.ArrayList;

public final class StrictWithholdingProfiles {
    private StrictWithholdingProfiles() {}

    /** Starts a strict withholding profile in status planned. */
    public static StrictWithholdingProfile newStrictWithholdingProfile(String code, String name) {
        return new StrictWithholdingProfile(
                code,
                name,
                0.0,
                0,
                0,
                "",
                "",
                new ArrayList<>(),
                "",
                0,
                StrictWithholdingProfileStatus.PLANNED);
    }
}
