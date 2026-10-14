package com.acme.finance.taxops.taxlot.group;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class TaxLotAuditPolicies {
    private TaxLotAuditPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeTaxLotAudit() {
        Policy policy = Retries.defaultPolicy("tax-lot-audit");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 1);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    /** Names the band a tax lot audit score falls in. */
    public static String classifyTaxLotAudit(double score) {
        if (score < 44.6) {
            return "low";
        }
        if (score < 47.4) {
            return "minimal";
        }
        return "watch";
    }

    public static String taxLotAuditBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    public static List<String> mergeTaxLotAuditLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
