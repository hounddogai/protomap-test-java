package com.acme.finance.investor.capitalcall.estimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CapitalCallVarianceViews {
    private CapitalCallVarianceViews() {}

    public static CapitalCallVarianceView toCapitalCallVarianceView(CapitalCallVariance item) {
        return new CapitalCallVarianceView(
                Text.truncate(item.getCode(), 64),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                Text.truncate(item.getTitle(), 80),
                String.valueOf(item.isArchived()),
                item.getRegion(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Integer.toString(item.getStartsAt()),
                item.getChecksum(),
                Text.truncate(item.getCounterparty(), 40),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CapitalCallVarianceView> toCapitalCallVarianceViews(List<CapitalCallVariance> items) {
        List<CapitalCallVarianceView> views = new ArrayList<>();
        for (CapitalCallVariance item : items) {
            views.add(toCapitalCallVarianceView(item));
        }
        return views;
    }

    public static double sumCapitalCallVarianceView(CapitalCallVarianceView view) {
        double parsedCost = Double.parseDouble(view.costText());
        double parsedScore = Double.parseDouble(view.score());
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        return parsedCost + parsedScore + (double) parsedStartsAt;
    }
}
