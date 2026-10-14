package com.acme.finance.closeops.accrual.quota;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StrictAccrualTargetViews {
    private StrictAccrualTargetViews() {}

    public static StrictAccrualTargetView toStrictAccrualTargetView(StrictAccrualTarget item) {
        return new StrictAccrualTargetView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getAttempts()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                Integer.toString(item.getVersion()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                Integer.toString(item.getPriority()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                Integer.toString(item.getLimit()),
                Text.truncate(item.getCounterparty(), 120),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StrictAccrualTargetView> toStrictAccrualTargetViews(List<StrictAccrualTarget> items) {
        List<StrictAccrualTargetView> views = new ArrayList<>();
        for (StrictAccrualTarget item : items) {
            views.add(toStrictAccrualTargetView(item));
        }
        return views;
    }

    public static double sumStrictAccrualTargetView(StrictAccrualTargetView view) {
        int parsedAttempts = Integer.parseInt(view.attempts());
        double parsedCeiling = Double.parseDouble(view.ceiling());
        int parsedVersion = Integer.parseInt(view.version());
        return (double) parsedAttempts + parsedCeiling + (double) parsedVersion;
    }
}
