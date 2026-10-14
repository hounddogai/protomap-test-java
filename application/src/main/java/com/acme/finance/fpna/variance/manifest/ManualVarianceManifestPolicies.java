package com.acme.finance.fpna.variance.manifest;

import java.util.Locale;

public final class ManualVarianceManifestPolicies {
    private ManualVarianceManifestPolicies() {}

    /** Names the band a manual variance manifest score falls in. */
    public static String classifyManualVarianceManifest(double score) {
        if (score < 57.0) {
            return "elevated";
        }
        if (score < 74.5) {
            return "ok";
        }
        return "critical";
    }

    /** Puts a manual variance manifest code in its canonical MVM- form. */
    public static String normalizeManualVarianceManifestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("MVM-")) {
            return clean;
        }
        return String.format("MVM-%s", clean.replace(" ", "-"));
    }
}
