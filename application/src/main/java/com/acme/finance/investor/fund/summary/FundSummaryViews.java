package com.acme.finance.investor.fund.summary;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FundSummaryViews {
    private FundSummaryViews() {}

    public static FundSummaryView toFundSummaryView(FundSummary item) {
        return new FundSummaryView(
                item.getCode(),
                item.getName(),
                item.getChannel(),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                item.getCurrency(),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                Integer.toString(item.getWindowDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FundSummaryView> toFundSummaryViews(List<FundSummary> items) {
        List<FundSummaryView> views = new ArrayList<>();
        for (FundSummary item : items) {
            views.add(toFundSummaryView(item));
        }
        return views;
    }

    public static double sumFundSummaryView(FundSummaryView view) {
        double parsedPrincipal = Double.parseDouble(view.principal());
        double parsedBudget = Double.parseDouble(view.budget());
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        return parsedPrincipal + parsedBudget + parsedFloorValue;
    }
}
