package com.acme.finance.investor.distribution.adjustment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DistributionBundleViews {
    private DistributionBundleViews() {}

    public static DistributionBundleView toDistributionBundleView(DistributionBundle item) {
        return new DistributionBundleView(
                item.getCode(),
                Text.truncate(item.getName(), 120),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                item.getUnit(),
                String.valueOf(item.isArchived()),
                Integer.toString(item.getPriority()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DistributionBundleView> toDistributionBundleViews(List<DistributionBundle> items) {
        List<DistributionBundleView> views = new ArrayList<>();
        for (DistributionBundle item : items) {
            views.add(toDistributionBundleView(item));
        }
        return views;
    }

    public static double sumDistributionBundleView(DistributionBundleView view) {
        double parsedRate = Double.parseDouble(view.rateText());
        int parsedPriority = Integer.parseInt(view.priority());
        return parsedRate + (double) parsedPriority;
    }
}
