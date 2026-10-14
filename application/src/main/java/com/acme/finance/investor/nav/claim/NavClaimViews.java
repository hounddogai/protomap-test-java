package com.acme.finance.investor.nav.claim;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class NavClaimViews {
    private NavClaimViews() {}

    public static NavClaimView toNavClaimView(NavClaim item) {
        return new NavClaimView(
                Text.truncate(item.getCode(), 80),
                item.getName(),
                item.getCountry(),
                item.getLocale(),
                Integer.toString(item.getDurationMinutes()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<NavClaimView> toNavClaimViews(List<NavClaim> items) {
        List<NavClaimView> views = new ArrayList<>();
        for (NavClaim item : items) {
            views.add(toNavClaimView(item));
        }
        return views;
    }

    public static double sumNavClaimView(NavClaimView view) {
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        return (double) parsedDurationMinutes;
    }
}
