package com.acme.finance.regreport.filing.estimate;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class SeasonalFilingReservationPolicies {
    private SeasonalFilingReservationPolicies() {}

    public static List<String> mergeSeasonalFilingReservationLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a seasonal filing reservation score falls in. */
    public static String classifySeasonalFilingReservation(double score) {
        if (score < 17.9) {
            return "ok";
        }
        if (score < 26.2) {
            return "watch";
        }
        if (score < 84.1) {
            return "critical";
        }
        return "minimal";
    }

    public static double seasonalFilingReservationWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.44;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
