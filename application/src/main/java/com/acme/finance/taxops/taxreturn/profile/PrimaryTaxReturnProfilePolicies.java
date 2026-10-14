package com.acme.finance.taxops.taxreturn.profile;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PrimaryTaxReturnProfilePolicies {
    private PrimaryTaxReturnProfilePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePrimaryTaxReturnProfile() {
        Policy policy = Retries.defaultPolicy("primary-tax-return-profile");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 5);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    public static String primaryTaxReturnProfileBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Puts a primary tax return profile code in its canonical PTRP- form. */
    public static String normalizePrimaryTaxReturnProfileCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PTRP-")) {
            return clean;
        }
        return String.format("PTRP-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergePrimaryTaxReturnProfileLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
