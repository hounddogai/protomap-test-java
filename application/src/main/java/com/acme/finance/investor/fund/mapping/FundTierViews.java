package com.acme.finance.investor.fund.mapping;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FundTierViews {
    private FundTierViews() {}

    public static FundTierView toFundTierView(FundTier item) {
        return new FundTierView(
                item.getCode(),
                Text.truncate(item.getTitle(), 40),
                item.getSegment(),
                Integer.toString(item.getTenorDays()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                item.getName(),
                Integer.toString(item.getQuantity()),
                Integer.toString(item.getDurationMinutes()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                Integer.toString(item.getAttempts()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FundTierView> toFundTierViews(List<FundTier> items) {
        List<FundTierView> views = new ArrayList<>();
        for (FundTier item : items) {
            views.add(toFundTierView(item));
        }
        return views;
    }

    public static double sumFundTierView(FundTierView view) {
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        double parsedExposure = Double.parseDouble(view.exposure());
        double parsedCeiling = Double.parseDouble(view.ceiling());
        return (double) parsedTenorDays + parsedExposure + parsedCeiling;
    }
}
