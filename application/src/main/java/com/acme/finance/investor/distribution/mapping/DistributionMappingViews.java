package com.acme.finance.investor.distribution.mapping;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DistributionMappingViews {
    private DistributionMappingViews() {}

    public static DistributionMappingView toDistributionMappingView(DistributionMapping item) {
        return new DistributionMappingView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getPriority()),
                Integer.toString(item.getTenorDays()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                Text.truncate(item.getReviewer(), 64),
                item.getPhone(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DistributionMappingView> toDistributionMappingViews(List<DistributionMapping> items) {
        List<DistributionMappingView> views = new ArrayList<>();
        for (DistributionMapping item : items) {
            views.add(toDistributionMappingView(item));
        }
        return views;
    }

    public static double sumDistributionMappingView(DistributionMappingView view) {
        int parsedPriority = Integer.parseInt(view.priority());
        int parsedTenorDays = Integer.parseInt(view.tenorDaysText());
        double parsedMinimum = Double.parseDouble(view.minimum());
        return (double) parsedPriority + (double) parsedTenorDays + parsedMinimum;
    }
}
