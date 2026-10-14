package com.acme.finance.regreport.template.window;

public final class WeightedTemplateDigests {
    private WeightedTemplateDigests() {}

    /** Starts a weighted template digest in status open. */
    public static WeightedTemplateDigest newWeightedTemplateDigest(String code, String title) {
        return new WeightedTemplateDigest(
                code,
                title,
                0,
                0.0,
                0.0,
                0.0,
                0.0,
                "",
                false,
                0,
                0,
                WeightedTemplateDigestStatus.OPEN);
    }
}
