package com.acme.finance.investor.distribution.variance;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DistributionRequestViews {
    private DistributionRequestViews() {}

    public static DistributionRequestView toDistributionRequestView(DistributionRequest item) {
        return new DistributionRequestView(
                Text.truncate(item.getCode(), 120),
                item.getLabel(),
                item.getSegment(),
                Integer.toString(item.getPriority()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DistributionRequestView> toDistributionRequestViews(List<DistributionRequest> items) {
        List<DistributionRequestView> views = new ArrayList<>();
        for (DistributionRequest item : items) {
            views.add(toDistributionRequestView(item));
        }
        return views;
    }

    public static double sumDistributionRequestView(DistributionRequestView view) {
        int parsedPriority = Integer.parseInt(view.priority());
        return (double) parsedPriority;
    }
}
