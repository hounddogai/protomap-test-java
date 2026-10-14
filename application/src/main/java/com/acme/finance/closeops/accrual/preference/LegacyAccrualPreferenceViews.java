package com.acme.finance.closeops.accrual.preference;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LegacyAccrualPreferenceViews {
    private LegacyAccrualPreferenceViews() {}

    public static LegacyAccrualPreferenceView toLegacyAccrualPreferenceView(LegacyAccrualPreference item) {
        return new LegacyAccrualPreferenceView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getEndsAt()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                Text.truncate(item.getEntityCode(), 64),
                item.getReviewer(),
                Integer.toString(item.getAttempts()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                Text.truncate(item.getSource(), 120),
                Integer.toString(item.getRetries()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LegacyAccrualPreferenceView> toLegacyAccrualPreferenceViews(List<LegacyAccrualPreference> items) {
        List<LegacyAccrualPreferenceView> views = new ArrayList<>();
        for (LegacyAccrualPreference item : items) {
            views.add(toLegacyAccrualPreferenceView(item));
        }
        return views;
    }

    public static double sumLegacyAccrualPreferenceView(LegacyAccrualPreferenceView view) {
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        double parsedWeight = Double.parseDouble(view.weight());
        int parsedAttempts = Integer.parseInt(view.attempts());
        return (double) parsedEndsAt + parsedWeight + (double) parsedAttempts;
    }
}
