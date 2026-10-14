package com.acme.finance.taxops.taxreturn.review;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class TaxReturnMappingPolicies {
    private TaxReturnMappingPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeTaxReturnMapping() {
        Policy policy = Retries.defaultPolicy("tax-return-mapping");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 3);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    /** Puts a tax return mapping code in its canonical TRM- form. */
    public static String normalizeTaxReturnMappingCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("TRM-")) {
            return clean;
        }
        return String.format("TRM-%s", clean.replace(" ", "-"));
    }
}
