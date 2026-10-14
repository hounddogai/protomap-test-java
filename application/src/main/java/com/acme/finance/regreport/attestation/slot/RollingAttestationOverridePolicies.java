package com.acme.finance.regreport.attestation.slot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RollingAttestationOverridePolicies {
    private RollingAttestationOverridePolicies() {}

    /** Puts a rolling attestation override code in its canonical RAO- form. */
    public static String normalizeRollingAttestationOverrideCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RAO-")) {
            return clean;
        }
        return String.format("RAO-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeRollingAttestationOverrideLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
