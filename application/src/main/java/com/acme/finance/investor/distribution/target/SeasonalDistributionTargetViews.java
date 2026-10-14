package com.acme.finance.investor.distribution.target;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SeasonalDistributionTargetViews {
    private SeasonalDistributionTargetViews() {}

    public static SeasonalDistributionTargetView toSeasonalDistributionTargetView(SeasonalDistributionTarget item) {
        return new SeasonalDistributionTargetView(
                Text.truncate(item.getCode(), 120),
                item.getTitle(),
                item.getCurrency(),
                item.getGlAccount(),
                String.valueOf(item.isArchived()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                Integer.toString(item.getVersion()),
                item.getSegment(),
                String.valueOf(item.isVisible()),
                Integer.toString(item.getTenorDays()),
                Integer.toString(item.getEndsAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SeasonalDistributionTargetView> toSeasonalDistributionTargetViews(List<SeasonalDistributionTarget> items) {
        List<SeasonalDistributionTargetView> views = new ArrayList<>();
        for (SeasonalDistributionTarget item : items) {
            views.add(toSeasonalDistributionTargetView(item));
        }
        return views;
    }

    public static double sumSeasonalDistributionTargetView(SeasonalDistributionTargetView view) {
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        int parsedVersion = Integer.parseInt(view.version());
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        return parsedTaxRate + (double) parsedVersion + (double) parsedTenorDays;
    }
}
