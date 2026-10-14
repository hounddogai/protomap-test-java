package com.acme.finance.investor.nav.batch;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class NavLedgerViews {
    private NavLedgerViews() {}

    public static NavLedgerView toNavLedgerView(NavLedger item) {
        return new NavLedgerView(
                Text.truncate(item.getCode(), 64),
                item.getName(),
                item.getEntityCode(),
                item.getCountry(),
                Integer.toString(item.getStartsAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<NavLedgerView> toNavLedgerViews(List<NavLedger> items) {
        List<NavLedgerView> views = new ArrayList<>();
        for (NavLedger item : items) {
            views.add(toNavLedgerView(item));
        }
        return views;
    }

    public static double sumNavLedgerView(NavLedgerView view) {
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        return (double) parsedStartsAt;
    }
}
