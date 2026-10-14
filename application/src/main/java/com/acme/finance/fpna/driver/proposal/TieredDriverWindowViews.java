package com.acme.finance.fpna.driver.proposal;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TieredDriverWindowViews {
    private TieredDriverWindowViews() {}

    public static TieredDriverWindowView toTieredDriverWindowView(TieredDriverWindow item) {
        return new TieredDriverWindowView(
                Text.truncate(item.getCode(), 64),
                Text.truncate(item.getName(), 64),
                item.getCountry(),
                Integer.toString(item.getWindowDays()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                Integer.toString(item.getEndsAt()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                Text.truncate(item.getCategory(), 40),
                item.getUnit(),
                Integer.toString(item.getRevision()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TieredDriverWindowView> toTieredDriverWindowViews(List<TieredDriverWindow> items) {
        List<TieredDriverWindowView> views = new ArrayList<>();
        for (TieredDriverWindow item : items) {
            views.add(toTieredDriverWindowView(item));
        }
        return views;
    }

    public static double sumTieredDriverWindowView(TieredDriverWindowView view) {
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        double parsedBudget = Double.parseDouble(view.budget());
        double parsedMaximum = Double.parseDouble(view.maximum());
        return (double) parsedWindowDays + parsedBudget + parsedMaximum;
    }
}
