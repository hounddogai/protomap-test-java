package com.acme.finance.leasing.paymentschedule.recorditem;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledPaymentScheduleRecordPolicies {
    private ScheduledPaymentScheduleRecordPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeScheduledPaymentScheduleRecord() {
        Policy policy = Retries.defaultPolicy("scheduled-payment-schedule-record");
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

    /** Puts a scheduled payment schedule record code in its canonical SPSR- form. */
    public static String normalizeScheduledPaymentScheduleRecordCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SPSR-")) {
            return clean;
        }
        return String.format("SPSR-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeScheduledPaymentScheduleRecordLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a scheduled payment schedule record score falls in. */
    public static String classifyScheduledPaymentScheduleRecord(double score) {
        if (score < 26.4) {
            return "low";
        }
        if (score < 31.1) {
            return "watch";
        }
        if (score < 71.4) {
            return "elevated";
        }
        return "minimal";
    }
}
