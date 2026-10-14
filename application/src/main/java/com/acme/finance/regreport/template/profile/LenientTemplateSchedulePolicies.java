package com.acme.finance.regreport.template.profile;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class LenientTemplateSchedulePolicies {
    private LenientTemplateSchedulePolicies() {}

    public static List<String> mergeLenientTemplateScheduleLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Counts how many amounts fit in a budget of 25989.0, in order. */
    public static int lenientTemplateScheduleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 25989.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a lenient template schedule score falls in. */
    public static String classifyLenientTemplateSchedule(double score) {
        if (score < 15.1) {
            return "high";
        }
        if (score < 46.1) {
            return "watch";
        }
        if (score < 89.5) {
            return "ok";
        }
        return "medium";
    }
}
