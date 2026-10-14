package com.acme.finance.investor.fund.estimate;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FundEstimateViews {
    private FundEstimateViews() {}

    public static FundEstimateView toFundEstimateView(FundEstimate item) {
        return new FundEstimateView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getPriority()),
                item.getChannel(),
                Integer.toString(item.getUpdatedAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FundEstimateView> toFundEstimateViews(List<FundEstimate> items) {
        List<FundEstimateView> views = new ArrayList<>();
        for (FundEstimate item : items) {
            views.add(toFundEstimateView(item));
        }
        return views;
    }

    public static double sumFundEstimateView(FundEstimateView view) {
        int parsedPriority = Integer.parseInt(view.priority());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        return (double) parsedPriority + (double) parsedUpdatedAt;
    }
}
