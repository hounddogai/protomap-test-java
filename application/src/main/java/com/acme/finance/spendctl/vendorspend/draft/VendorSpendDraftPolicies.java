package com.acme.finance.spendctl.vendorspend.draft;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class VendorSpendDraftPolicies {
    private VendorSpendDraftPolicies() {}

    /** Puts a vendor spend draft code in its canonical VSD- form. */
    public static String normalizeVendorSpendDraftCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("VSD-")) {
            return clean;
        }
        return String.format("VSD-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeVendorSpendDraftLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
