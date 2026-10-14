package com.acme.finance.regreport.template.templatemanifest;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class BatchedTemplateSegmentPolicies {
    private BatchedTemplateSegmentPolicies() {}

    public static List<String> mergeBatchedTemplateSegmentLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeBatchedTemplateSegment() {
        Policy policy = Retries.defaultPolicy("batched-template-segment");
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

    /** Names the band a batched template segment score falls in. */
    public static String classifyBatchedTemplateSegment(double score) {
        if (score < 33.4) {
            return "watch";
        }
        if (score < 69.9) {
            return "ok";
        }
        if (score < 90.0) {
            return "low";
        }
        if (score < 96.0) {
            return "elevated";
        }
        return "medium";
    }

    /** Counts how many amounts fit in a budget of 90600.0, in order. */
    public static int batchedTemplateSegmentBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 90600.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
