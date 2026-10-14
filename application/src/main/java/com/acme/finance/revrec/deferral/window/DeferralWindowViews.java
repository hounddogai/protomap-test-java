package com.acme.finance.revrec.deferral.window;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DeferralWindowViews {
    private DeferralWindowViews() {}

    public static DeferralWindowView toDeferralWindowView(DeferralWindow item) {
        return new DeferralWindowView(
                Text.truncate(item.getCode(), 80),
                Text.truncate(item.getTitle(), 120),
                item.getCountry(),
                Integer.toString(item.getRetries()),
                item.getCurrency(),
                String.valueOf(item.isApproved()),
                Text.truncate(item.getSummary(), 80),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                item.getContactEmail(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DeferralWindowView> toDeferralWindowViews(List<DeferralWindow> items) {
        List<DeferralWindowView> views = new ArrayList<>();
        for (DeferralWindow item : items) {
            views.add(toDeferralWindowView(item));
        }
        return views;
    }

    public static double sumDeferralWindowView(DeferralWindowView view) {
        int parsedRetries = Integer.parseInt(view.retries());
        double parsedCost = Double.parseDouble(view.cost());
        return (double) parsedRetries + parsedCost;
    }
}
