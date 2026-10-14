package com.acme.finance.investor.nav.template;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class NavExceptionViews {
    private NavExceptionViews() {}

    public static NavExceptionView toNavExceptionView(NavException item) {
        return new NavExceptionView(
                item.getCode(),
                item.getName(),
                item.getCountry(),
                Integer.toString(item.getEndsAt()),
                Text.truncate(item.getReviewer(), 120),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                item.getCounterparty(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<NavExceptionView> toNavExceptionViews(List<NavException> items) {
        List<NavExceptionView> views = new ArrayList<>();
        for (NavException item : items) {
            views.add(toNavExceptionView(item));
        }
        return views;
    }

    public static double sumNavExceptionView(NavExceptionView view) {
        int parsedEndsAt = Integer.parseInt(view.endsAtText());
        double parsedDiscount = Double.parseDouble(view.discount());
        return (double) parsedEndsAt + parsedDiscount;
    }
}
