package com.acme.finance.regreport.validation.manifest;

import java.util.ArrayList;

public final class ValidationManifests {
    private ValidationManifests() {}

    /** Starts a validation manifest in status open. */
    public static ValidationManifest newValidationManifest(String code, String name) {
        return new ValidationManifest(code, name, "", 0.0, 0, 0, "", new ArrayList<>(), ValidationManifestStatus.OPEN);
    }
}
