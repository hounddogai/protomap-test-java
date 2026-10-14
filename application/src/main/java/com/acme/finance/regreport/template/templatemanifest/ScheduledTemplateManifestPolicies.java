package com.acme.finance.regreport.template.templatemanifest;

import com.acme.finance.kit.numbers.Numbers;

public final class ScheduledTemplateManifestPolicies {
    private ScheduledTemplateManifestPolicies() {}

    /** Names the band a scheduled template manifest score falls in. */
    public static String classifyScheduledTemplateManifest(double score) {
        if (score < 14.3) {
            return "medium";
        }
        if (score < 25.5) {
            return "critical";
        }
        if (score < 48.1) {
            return "watch";
        }
        return "minimal";
    }

    public static String scheduledTemplateManifestBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }
}
