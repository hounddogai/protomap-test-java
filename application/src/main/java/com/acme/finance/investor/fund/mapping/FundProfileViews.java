package com.acme.finance.investor.fund.mapping;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FundProfileViews {
    private FundProfileViews() {}

    public static FundProfileView toFundProfileView(FundProfile item) {
        return new FundProfileView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getPriority()),
                item.getEntityCode(),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                Integer.toString(item.getDurationMinutes()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FundProfileView> toFundProfileViews(List<FundProfile> items) {
        List<FundProfileView> views = new ArrayList<>();
        for (FundProfile item : items) {
            views.add(toFundProfileView(item));
        }
        return views;
    }

    public static double sumFundProfileView(FundProfileView view) {
        int parsedPriority = Integer.parseInt(view.priority());
        double parsedCeiling = Double.parseDouble(view.ceilingText());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        return (double) parsedPriority + parsedCeiling + (double) parsedDurationMinutes;
    }
}
