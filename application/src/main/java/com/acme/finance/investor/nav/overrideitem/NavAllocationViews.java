package com.acme.finance.investor.nav.overrideitem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class NavAllocationViews {
    private NavAllocationViews() {}

    public static NavAllocationView toNavAllocationView(NavAllocation item) {
        return new NavAllocationView(
                item.getCode(),
                item.getLabel(),
                Text.truncate(item.getNotes(), 80),
                item.getCategory(),
                item.getCountry(),
                Text.truncate(item.getTitle(), 120),
                String.valueOf(item.isPinned()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<NavAllocationView> toNavAllocationViews(List<NavAllocation> items) {
        List<NavAllocationView> views = new ArrayList<>();
        for (NavAllocation item : items) {
            views.add(toNavAllocationView(item));
        }
        return views;
    }

    public static double sumNavAllocationView(NavAllocationView view) {
        double parsedScore = Double.parseDouble(view.scoreText());
        return parsedScore;
    }
}
