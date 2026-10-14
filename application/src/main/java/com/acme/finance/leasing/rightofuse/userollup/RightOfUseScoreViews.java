package com.acme.finance.leasing.rightofuse.userollup;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RightOfUseScoreViews {
    private RightOfUseScoreViews() {}

    public static RightOfUseScoreView toRightOfUseScoreView(RightOfUseScore item) {
        return new RightOfUseScoreView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                item.getCategory(),
                item.getLedgerCode(),
                item.getLabel(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RightOfUseScoreView> toRightOfUseScoreViews(List<RightOfUseScore> items) {
        List<RightOfUseScoreView> views = new ArrayList<>();
        for (RightOfUseScore item : items) {
            views.add(toRightOfUseScoreView(item));
        }
        return views;
    }

    public static double sumRightOfUseScoreView(RightOfUseScoreView view) {
        double parsedAmount = Double.parseDouble(view.amount());
        double parsedDiscount = Double.parseDouble(view.discountText());
        return parsedAmount + parsedDiscount;
    }
}
