package com.acme.finance.credit.exposure.overrideitem;

import com.acme.finance.kit.numbers.Numbers;

public final class ExposureTemplatePolicies {
    private ExposureTemplatePolicies() {}

    /** Names the band a exposure template score falls in. */
    public static String classifyExposureTemplate(double score) {
        if (score < 1.4) {
            return "low";
        }
        if (score < 79.7) {
            return "watch";
        }
        return "high";
    }

    public static String exposureTemplateBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }
}
