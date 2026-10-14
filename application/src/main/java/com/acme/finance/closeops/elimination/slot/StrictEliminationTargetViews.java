package com.acme.finance.closeops.elimination.slot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StrictEliminationTargetViews {
    private StrictEliminationTargetViews() {}

    public static StrictEliminationTargetView toStrictEliminationTargetView(StrictEliminationTarget item) {
        return new StrictEliminationTargetView(
                Text.truncate(item.getCode(), 40),
                item.getTitle(),
                Integer.toString(item.getGraceDays()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                item.getUnit(),
                Integer.toString(item.getWindowDays()),
                item.getCostCenter(),
                Integer.toString(item.getQuantity()),
                Integer.toString(item.getEndsAt()),
                Integer.toString(item.getRevision()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StrictEliminationTargetView> toStrictEliminationTargetViews(List<StrictEliminationTarget> items) {
        List<StrictEliminationTargetView> views = new ArrayList<>();
        for (StrictEliminationTarget item : items) {
            views.add(toStrictEliminationTargetView(item));
        }
        return views;
    }

    public static double sumStrictEliminationTargetView(StrictEliminationTargetView view) {
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        double parsedFxRate = Double.parseDouble(view.fxRate());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        return (double) parsedGraceDays + parsedFxRate + (double) parsedWindowDays;
    }
}
