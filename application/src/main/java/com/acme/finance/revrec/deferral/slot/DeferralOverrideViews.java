package com.acme.finance.revrec.deferral.slot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DeferralOverrideViews {
    private DeferralOverrideViews() {}

    public static DeferralOverrideView toDeferralOverrideView(DeferralOverride item) {
        return new DeferralOverrideView(
                Text.truncate(item.getCode(), 40),
                Text.truncate(item.getLabel(), 40),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                item.getNotes(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Integer.toString(item.getGraceDays()),
                Integer.toString(item.getAttempts()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DeferralOverrideView> toDeferralOverrideViews(List<DeferralOverride> items) {
        List<DeferralOverrideView> views = new ArrayList<>();
        for (DeferralOverride item : items) {
            views.add(toDeferralOverrideView(item));
        }
        return views;
    }

    public static double sumDeferralOverrideView(DeferralOverrideView view) {
        double parsedCeiling = Double.parseDouble(view.ceilingText());
        double parsedMinimum = Double.parseDouble(view.minimumText());
        double parsedBudget = Double.parseDouble(view.budget());
        return parsedCeiling + parsedMinimum + parsedBudget;
    }
}
