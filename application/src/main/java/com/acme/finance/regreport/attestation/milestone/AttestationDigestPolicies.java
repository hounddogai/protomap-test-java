package com.acme.finance.regreport.attestation.milestone;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AttestationDigestPolicies {
    private AttestationDigestPolicies() {}

    public static List<String> mergeAttestationDigestLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a attestation digest code in its canonical AD- form. */
    public static String normalizeAttestationDigestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("AD-")) {
            return clean;
        }
        return String.format("AD-%s", clean.replace(" ", "-"));
    }
}
