package com.acme.finance.investor.distribution.budget;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DistributionSegmentViews {
    private DistributionSegmentViews() {}

    public static DistributionSegmentView toDistributionSegmentView(DistributionSegment item) {
        return new DistributionSegmentView(
                Text.truncate(item.getCode(), 120),
                item.getTitle(),
                Integer.toString(item.getLimit()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                item.getExternalRef(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DistributionSegmentView> toDistributionSegmentViews(List<DistributionSegment> items) {
        List<DistributionSegmentView> views = new ArrayList<>();
        for (DistributionSegment item : items) {
            views.add(toDistributionSegmentView(item));
        }
        return views;
    }

    public static double sumDistributionSegmentView(DistributionSegmentView view) {
        int parsedLimit = Integer.parseInt(view.limit());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        return (double) parsedLimit + parsedInterestRate;
    }
}
