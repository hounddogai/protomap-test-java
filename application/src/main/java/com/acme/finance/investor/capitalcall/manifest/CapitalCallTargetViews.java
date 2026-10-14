package com.acme.finance.investor.capitalcall.manifest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CapitalCallTargetViews {
    private CapitalCallTargetViews() {}

    public static CapitalCallTargetView toCapitalCallTargetView(CapitalCallTarget item) {
        return new CapitalCallTargetView(
                Text.truncate(item.getCode(), 120),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Text.truncate(item.getCurrency(), 120),
                item.getChecksum(),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                Integer.toString(item.getLimit()),
                Text.truncate(item.getSegment(), 120),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                Integer.toString(item.getStartsAt()),
                item.getCounterparty(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CapitalCallTargetView> toCapitalCallTargetViews(List<CapitalCallTarget> items) {
        List<CapitalCallTargetView> views = new ArrayList<>();
        for (CapitalCallTarget item : items) {
            views.add(toCapitalCallTargetView(item));
        }
        return views;
    }

    public static double sumCapitalCallTargetView(CapitalCallTargetView view) {
        double parsedScore = Double.parseDouble(view.score());
        double parsedWeight = Double.parseDouble(view.weight());
        int parsedLimit = Integer.parseInt(view.limit());
        return parsedScore + parsedWeight + (double) parsedLimit;
    }
}
