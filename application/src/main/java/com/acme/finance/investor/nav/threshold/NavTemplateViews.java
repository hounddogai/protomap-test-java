package com.acme.finance.investor.nav.threshold;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class NavTemplateViews {
    private NavTemplateViews() {}

    public static NavTemplateView toNavTemplateView(NavTemplate item) {
        return new NavTemplateView(
                item.getCode(),
                item.getName(),
                item.getCounterparty(),
                Text.truncate(item.getPhone(), 80),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                item.getTimezone(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.valueOf(item.isPinned()),
                Integer.toString(item.getLimit()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<NavTemplateView> toNavTemplateViews(List<NavTemplate> items) {
        List<NavTemplateView> views = new ArrayList<>();
        for (NavTemplate item : items) {
            views.add(toNavTemplateView(item));
        }
        return views;
    }

    public static double sumNavTemplateView(NavTemplateView view) {
        double parsedExposure = Double.parseDouble(view.exposureText());
        double parsedBudget = Double.parseDouble(view.budget());
        int parsedLimit = Integer.parseInt(view.limit());
        return parsedExposure + parsedBudget + (double) parsedLimit;
    }
}
