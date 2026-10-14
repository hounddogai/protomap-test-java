package com.acme.finance.leasing.renewal.assignment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RenewalOverrideViews {
    private RenewalOverrideViews() {}

    public static RenewalOverrideView toRenewalOverrideView(RenewalOverride item) {
        return new RenewalOverrideView(
                Text.truncate(item.getCode(), 64),
                Text.truncate(item.getTitle(), 120),
                Integer.toString(item.getEndsAt()),
                Integer.toString(item.getGraceDays()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Integer.toString(item.getBookingDate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RenewalOverrideView> toRenewalOverrideViews(List<RenewalOverride> items) {
        List<RenewalOverrideView> views = new ArrayList<>();
        for (RenewalOverride item : items) {
            views.add(toRenewalOverrideView(item));
        }
        return views;
    }

    public static double sumRenewalOverrideView(RenewalOverrideView view) {
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        int parsedGraceDays = Integer.parseInt(view.graceDaysText());
        double parsedBudget = Double.parseDouble(view.budget());
        return (double) parsedEndsAt + (double) parsedGraceDays + parsedBudget;
    }
}
