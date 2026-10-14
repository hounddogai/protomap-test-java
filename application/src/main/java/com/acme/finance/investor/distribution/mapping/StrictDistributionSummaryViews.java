package com.acme.finance.investor.distribution.mapping;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StrictDistributionSummaryViews {
    private StrictDistributionSummaryViews() {}

    public static StrictDistributionSummaryView toStrictDistributionSummaryView(StrictDistributionSummary item) {
        return new StrictDistributionSummaryView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                Integer.toString(item.getGraceDays()),
                item.getSource(),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                item.getSegment(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StrictDistributionSummaryView> toStrictDistributionSummaryViews(List<StrictDistributionSummary> items) {
        List<StrictDistributionSummaryView> views = new ArrayList<>();
        for (StrictDistributionSummary item : items) {
            views.add(toStrictDistributionSummaryView(item));
        }
        return views;
    }

    public static double sumStrictDistributionSummaryView(StrictDistributionSummaryView view) {
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimitText());
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        double parsedRate = Double.parseDouble(view.rate());
        return parsedApprovalLimit + (double) parsedGraceDays + parsedRate;
    }
}
