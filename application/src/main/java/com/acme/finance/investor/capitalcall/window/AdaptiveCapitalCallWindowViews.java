package com.acme.finance.investor.capitalcall.window;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveCapitalCallWindowViews {
    private AdaptiveCapitalCallWindowViews() {}

    public static AdaptiveCapitalCallWindowView toAdaptiveCapitalCallWindowView(AdaptiveCapitalCallWindow item) {
        return new AdaptiveCapitalCallWindowView(
                Text.truncate(item.getCode(), 40),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                item.getName(),
                Text.truncate(item.getContactEmail(), 64),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                Integer.toString(item.getStartsAt()),
                Integer.toString(item.getEndsAt()),
                String.valueOf(item.isVisible()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AdaptiveCapitalCallWindowView> toAdaptiveCapitalCallWindowViews(List<AdaptiveCapitalCallWindow> items) {
        List<AdaptiveCapitalCallWindowView> views = new ArrayList<>();
        for (AdaptiveCapitalCallWindow item : items) {
            views.add(toAdaptiveCapitalCallWindowView(item));
        }
        return views;
    }

    public static double sumAdaptiveCapitalCallWindowView(AdaptiveCapitalCallWindowView view) {
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        double parsedAmount = Double.parseDouble(view.amount());
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        return parsedInterestRate + parsedAmount + (double) parsedStartsAt;
    }
}
