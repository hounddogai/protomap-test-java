package com.acme.finance.spendctl.purchasecard.schedule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class PrimaryPurchaseCardSchedulePolicies {
    private PrimaryPurchaseCardSchedulePolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePrimaryPurchaseCardSchedule() {
        Policy policy = Retries.defaultPolicy("primary-purchase-card-schedule");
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

    /** Counts how many amounts fit in a budget of 58205.0, in order. */
    public static int primaryPurchaseCardScheduleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 58205.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String primaryPurchaseCardScheduleBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    public static List<String> mergePrimaryPurchaseCardScheduleLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
