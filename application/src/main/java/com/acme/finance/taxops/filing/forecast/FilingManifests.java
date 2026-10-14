package com.acme.finance.taxops.filing.forecast;

import java.util.ArrayList;

public final class FilingManifests {
    private FilingManifests() {}

    /** Starts a filing manifest in status planned. */
    public static FilingManifest newFilingManifest(String code, String name) {
        return new FilingManifest(
                code,
                name,
                0.0,
                new ArrayList<>(),
                "",
                "",
                "",
                "",
                0,
                false,
                FilingManifestStatus.PLANNED);
    }
}
