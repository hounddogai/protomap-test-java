package com.acme.finance.regreport.validation.profile;

import java.util.ArrayList;

public final class ValidationProfiles {
    private ValidationProfiles() {}

    /** Starts a validation profile in status planned. */
    public static ValidationProfile newValidationProfile(String code, String name) {
        return new ValidationProfile(
                code,
                name,
                "",
                new ArrayList<>(),
                0.0,
                0.0,
                "",
                0,
                ValidationProfileStatus.PLANNED);
    }
}
