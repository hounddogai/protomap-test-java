package com.acme.finance.taxops.taxlot.request;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class TaxLotAssignmentPolicies {
    private TaxLotAssignmentPolicies() {}

    public static String taxLotAssignmentBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    public static List<String> mergeTaxLotAssignmentLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeTaxLotAssignment() {
        Policy policy = Retries.defaultPolicy("tax-lot-assignment");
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

    /** Names the band a tax lot assignment score falls in. */
    public static String classifyTaxLotAssignment(double score) {
        if (score < 30.8) {
            return "low";
        }
        if (score < 46.2) {
            return "minimal";
        }
        return "watch";
    }
}
