package com.acme.finance.investor.nav.checkpoint;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class NavWindowViews {
    private NavWindowViews() {}

    public static NavWindowView toNavWindowView(NavWindow item) {
        return new NavWindowView(
                item.getCode(),
                Text.truncate(item.getLabel(), 80),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                Integer.toString(item.getPriority()),
                item.getLocale(),
                Integer.toString(item.getVersion()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Integer.toString(item.getAttempts()),
                Text.truncate(item.getChecksum(), 40),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<NavWindowView> toNavWindowViews(List<NavWindow> items) {
        List<NavWindowView> views = new ArrayList<>();
        for (NavWindow item : items) {
            views.add(toNavWindowView(item));
        }
        return views;
    }

    public static double sumNavWindowView(NavWindowView view) {
        double parsedMinimum = Double.parseDouble(view.minimumText());
        int parsedPriority = Integer.parseInt(view.priority());
        int parsedVersion = Integer.parseInt(view.version());
        return parsedMinimum + (double) parsedPriority + (double) parsedVersion;
    }
}
