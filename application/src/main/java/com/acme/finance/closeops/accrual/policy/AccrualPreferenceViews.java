package com.acme.finance.closeops.accrual.policy;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AccrualPreferenceViews {
    private AccrualPreferenceViews() {}

    public static AccrualPreferenceView toAccrualPreferenceView(AccrualPreference item) {
        return new AccrualPreferenceView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getStartsAt()),
                Integer.toString(item.getAttempts()),
                Text.truncate(item.getLabel(), 64),
                Text.truncate(item.getName(), 40),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AccrualPreferenceView> toAccrualPreferenceViews(List<AccrualPreference> items) {
        List<AccrualPreferenceView> views = new ArrayList<>();
        for (AccrualPreference item : items) {
            views.add(toAccrualPreferenceView(item));
        }
        return views;
    }

    public static double sumAccrualPreferenceView(AccrualPreferenceView view) {
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        int parsedAttempts = Integer.parseInt(view.attempts());
        return (double) parsedStartsAt + (double) parsedAttempts;
    }
}
