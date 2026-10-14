package com.acme.finance.spendctl.policybreach.regionalbreachwindow;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptivePolicyBreachWindowViews {
    private AdaptivePolicyBreachWindowViews() {}

    public static AdaptivePolicyBreachWindowView toAdaptivePolicyBreachWindowView(AdaptivePolicyBreachWindow item) {
        return new AdaptivePolicyBreachWindowView(
                item.getCode(),
                Text.truncate(item.getTitle(), 40),
                Integer.toString(item.getExpiresAt()),
                Integer.toString(item.getCreatedAt()),
                Integer.toString(item.getEndsAt()),
                Text.truncate(item.getSegment(), 80),
                item.getChannel(),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AdaptivePolicyBreachWindowView> toAdaptivePolicyBreachWindowViews(List<AdaptivePolicyBreachWindow> items) {
        List<AdaptivePolicyBreachWindowView> views = new ArrayList<>();
        for (AdaptivePolicyBreachWindow item : items) {
            views.add(toAdaptivePolicyBreachWindowView(item));
        }
        return views;
    }

    public static double sumAdaptivePolicyBreachWindowView(AdaptivePolicyBreachWindowView view) {
        int parsedExpiresAt = Integer.parseInt(view.expiresAtText());
        int parsedCreatedAt = Integer.parseInt(view.createdAtText());
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        return (double) parsedExpiresAt + (double) parsedCreatedAt + (double) parsedEndsAt;
    }
}
