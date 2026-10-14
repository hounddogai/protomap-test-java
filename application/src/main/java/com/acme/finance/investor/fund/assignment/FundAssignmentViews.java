package com.acme.finance.investor.fund.assignment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FundAssignmentViews {
    private FundAssignmentViews() {}

    public static FundAssignmentView toFundAssignmentView(FundAssignment item) {
        return new FundAssignmentView(
                item.getCode(),
                item.getLabel(),
                String.valueOf(item.isArchived()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.valueOf(item.isActive()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FundAssignmentView> toFundAssignmentViews(List<FundAssignment> items) {
        List<FundAssignmentView> views = new ArrayList<>();
        for (FundAssignment item : items) {
            views.add(toFundAssignmentView(item));
        }
        return views;
    }

    public static double sumFundAssignmentView(FundAssignmentView view) {
        double parsedWeight = Double.parseDouble(view.weight());
        return parsedWeight;
    }
}
