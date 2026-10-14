package com.acme.finance.taxops.provision.reservation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ProvisionReservationPolicies {
    private ProvisionReservationPolicies() {}

    /** Puts a provision reservation code in its canonical PR- form. */
    public static String normalizeProvisionReservationCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PR-")) {
            return clean;
        }
        return String.format("PR-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeProvisionReservationLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
