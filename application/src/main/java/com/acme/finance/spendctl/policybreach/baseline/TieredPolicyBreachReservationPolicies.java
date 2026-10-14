package com.acme.finance.spendctl.policybreach.baseline;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class TieredPolicyBreachReservationPolicies {
    private TieredPolicyBreachReservationPolicies() {}

    public static double tieredPolicyBreachReservationWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.91;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static List<String> mergeTieredPolicyBreachReservationLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
