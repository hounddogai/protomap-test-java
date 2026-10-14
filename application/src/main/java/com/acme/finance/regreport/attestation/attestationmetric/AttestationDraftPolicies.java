package com.acme.finance.regreport.attestation.attestationmetric;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AttestationDraftPolicies {
    private AttestationDraftPolicies() {}

    /** Puts a attestation draft code in its canonical AD- form. */
    public static String normalizeAttestationDraftCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("AD-")) {
            return clean;
        }
        return String.format("AD-%s", clean.replace(" ", "-"));
    }

    /** Names the band a attestation draft score falls in. */
    public static String classifyAttestationDraft(double score) {
        if (score < 43.7) {
            return "critical";
        }
        if (score < 80.5) {
            return "elevated";
        }
        return "ok";
    }

    public static List<String> mergeAttestationDraftLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
