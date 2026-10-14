package com.acme.finance.investor.distribution.policy;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DistributionPolicyViews {
    private DistributionPolicyViews() {}

    public static DistributionPolicyView toDistributionPolicyView(DistributionPolicy item) {
        return new DistributionPolicyView(
                Text.truncate(item.getCode(), 40),
                Text.truncate(item.getName(), 120),
                item.getSource(),
                Integer.toString(item.getDurationMinutes()),
                String.valueOf(item.isArchived()),
                Text.truncate(item.getPhone(), 80),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.valueOf(item.isPinned()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DistributionPolicyView> toDistributionPolicyViews(List<DistributionPolicy> items) {
        List<DistributionPolicyView> views = new ArrayList<>();
        for (DistributionPolicy item : items) {
            views.add(toDistributionPolicyView(item));
        }
        return views;
    }

    public static double sumDistributionPolicyView(DistributionPolicyView view) {
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        double parsedCeiling = Double.parseDouble(view.ceiling());
        return (double) parsedDurationMinutes + parsedCeiling;
    }
}
