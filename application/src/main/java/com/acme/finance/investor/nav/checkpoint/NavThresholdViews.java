package com.acme.finance.investor.nav.checkpoint;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class NavThresholdViews {
    private NavThresholdViews() {}

    public static NavThresholdView toNavThresholdView(NavThreshold item) {
        return new NavThresholdView(
                item.getCode(),
                Text.truncate(item.getTitle(), 64),
                Integer.toString(item.getGraceDays()),
                Text.truncate(item.getFiscalPeriod(), 64),
                Integer.toString(item.getAttempts()),
                item.getCountry(),
                Integer.toString(item.getQuantity()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<NavThresholdView> toNavThresholdViews(List<NavThreshold> items) {
        List<NavThresholdView> views = new ArrayList<>();
        for (NavThreshold item : items) {
            views.add(toNavThresholdView(item));
        }
        return views;
    }

    public static double sumNavThresholdView(NavThresholdView view) {
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        int parsedAttempts = Integer.parseInt(view.attemptsText());
        int parsedQuantity = Integer.parseInt(view.quantity());
        return (double) parsedGraceDays + (double) parsedAttempts + (double) parsedQuantity;
    }
}
