package com.acme.finance.regreport.validation.quota;

import java.util.ArrayList;

public final class ValidationBundles {
    private ValidationBundles() {}

    /** Starts a validation bundle in status planned. */
    public static ValidationBundle newValidationBundle(String code, String name) {
        return new ValidationBundle(
                code,
                name,
                "",
                "",
                0,
                new ArrayList<>(),
                "",
                0.0,
                false,
                ValidationBundleStatus.PLANNED);
    }
}
