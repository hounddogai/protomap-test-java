package com.acme.finance.closeops.elimination.preference;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class EliminationPreferenceViews {
    private EliminationPreferenceViews() {}

    public static EliminationPreferenceView toEliminationPreferenceView(EliminationPreference item) {
        return new EliminationPreferenceView(
                Text.truncate(item.getCode(), 40),
                Text.truncate(item.getTitle(), 80),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Text.truncate(item.getNotes(), 80),
                Integer.toString(item.getEndsAt()),
                item.getEntityCode(),
                item.getSegment(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<EliminationPreferenceView> toEliminationPreferenceViews(List<EliminationPreference> items) {
        List<EliminationPreferenceView> views = new ArrayList<>();
        for (EliminationPreference item : items) {
            views.add(toEliminationPreferenceView(item));
        }
        return views;
    }

    public static double sumEliminationPreferenceView(EliminationPreferenceView view) {
        double parsedBudget = Double.parseDouble(view.budgetText());
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        return parsedBudget + (double) parsedEndsAt;
    }
}
