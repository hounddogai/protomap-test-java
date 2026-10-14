package com.acme.finance.investor.capitalcall.forecast;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CapitalCallOverrideViews {
    private CapitalCallOverrideViews() {}

    public static CapitalCallOverrideView toCapitalCallOverrideView(CapitalCallOverride item) {
        return new CapitalCallOverrideView(
                Text.truncate(item.getCode(), 64),
                item.getTitle(),
                item.getReviewer(),
                item.getSource(),
                item.getCurrency(),
                String.valueOf(item.isArchived()),
                Integer.toString(item.getPriority()),
                Integer.toString(item.getRevision()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                item.getFiscalPeriod(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CapitalCallOverrideView> toCapitalCallOverrideViews(List<CapitalCallOverride> items) {
        List<CapitalCallOverrideView> views = new ArrayList<>();
        for (CapitalCallOverride item : items) {
            views.add(toCapitalCallOverrideView(item));
        }
        return views;
    }

    public static double sumCapitalCallOverrideView(CapitalCallOverrideView view) {
        int parsedPriority = Integer.parseInt(view.priority());
        int parsedRevision = Integer.parseInt(view.revision());
        double parsedDiscount = Double.parseDouble(view.discount());
        return (double) parsedPriority + (double) parsedRevision + parsedDiscount;
    }
}
