package com.acme.finance.taxops.nexus.template;

import java.util.Locale;

public final class PendingNexusTemplatePolicies {
    private PendingNexusTemplatePolicies() {}

    public static int pendingNexusTemplateSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 60;
    }

    /** Puts a pending nexus template code in its canonical PNT- form. */
    public static String normalizePendingNexusTemplateCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PNT-")) {
            return clean;
        }
        return String.format("PNT-%s", clean.replace(" ", "-"));
    }
}
