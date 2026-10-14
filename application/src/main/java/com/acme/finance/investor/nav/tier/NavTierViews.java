package com.acme.finance.investor.nav.tier;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class NavTierViews {
    private NavTierViews() {}

    public static NavTierView toNavTierView(NavTier item) {
        return new NavTierView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                item.getSegment(),
                item.getEntityCode(),
                Text.truncate(item.getSource(), 64),
                Integer.toString(item.getEndsAt()),
                Integer.toString(item.getUpdatedAt()),
                String.valueOf(item.isApproved()),
                Integer.toString(item.getCapacity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<NavTierView> toNavTierViews(List<NavTier> items) {
        List<NavTierView> views = new ArrayList<>();
        for (NavTier item : items) {
            views.add(toNavTierView(item));
        }
        return views;
    }

    public static double sumNavTierView(NavTierView view) {
        double parsedRate = Double.parseDouble(view.rate());
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        return parsedRate + (double) parsedEndsAt + (double) parsedUpdatedAt;
    }
}
