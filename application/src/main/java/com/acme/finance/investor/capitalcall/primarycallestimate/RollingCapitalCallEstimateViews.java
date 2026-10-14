package com.acme.finance.investor.capitalcall.primarycallestimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RollingCapitalCallEstimateViews {
    private RollingCapitalCallEstimateViews() {}

    public static RollingCapitalCallEstimateView toRollingCapitalCallEstimateView(RollingCapitalCallEstimate item) {
        return new RollingCapitalCallEstimateView(
                Text.truncate(item.getCode(), 64),
                Text.truncate(item.getLabel(), 40),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                Text.truncate(item.getNotes(), 80),
                Integer.toString(item.getVersion()),
                item.getDescription(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RollingCapitalCallEstimateView> toRollingCapitalCallEstimateViews(List<RollingCapitalCallEstimate> items) {
        List<RollingCapitalCallEstimateView> views = new ArrayList<>();
        for (RollingCapitalCallEstimate item : items) {
            views.add(toRollingCapitalCallEstimateView(item));
        }
        return views;
    }

    public static double sumRollingCapitalCallEstimateView(RollingCapitalCallEstimateView view) {
        double parsedCeiling = Double.parseDouble(view.ceilingText());
        int parsedVersion = Integer.parseInt(view.versionText());
        return parsedCeiling + (double) parsedVersion;
    }
}
