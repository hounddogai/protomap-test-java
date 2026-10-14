package com.acme.finance.taxops.nexus.target;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LegacyNexusEntryPolicies {
    private LegacyNexusEntryPolicies() {}

    public static List<String> mergeLegacyNexusEntryLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a legacy nexus entry code in its canonical LNE- form. */
    public static String normalizeLegacyNexusEntryCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LNE-")) {
            return clean;
        }
        return String.format("LNE-%s", clean.replace(" ", "-"));
    }
}
