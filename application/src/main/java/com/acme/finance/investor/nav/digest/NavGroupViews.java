package com.acme.finance.investor.nav.digest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class NavGroupViews {
    private NavGroupViews() {}

    public static NavGroupView toNavGroupView(NavGroup item) {
        return new NavGroupView(
                item.getCode(),
                Text.truncate(item.getLabel(), 40),
                Integer.toString(item.getQuantity()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                item.getUnit(),
                item.getChecksum(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<NavGroupView> toNavGroupViews(List<NavGroup> items) {
        List<NavGroupView> views = new ArrayList<>();
        for (NavGroup item : items) {
            views.add(toNavGroupView(item));
        }
        return views;
    }

    public static double sumNavGroupView(NavGroupView view) {
        int parsedQuantity = Integer.parseInt(view.quantity());
        double parsedScore = Double.parseDouble(view.scoreText());
        return (double) parsedQuantity + parsedScore;
    }
}
