package com.acme.finance.investor.capitalcall.policy;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StrictCapitalCallOverrideViews {
    private StrictCapitalCallOverrideViews() {}

    public static StrictCapitalCallOverrideView toStrictCapitalCallOverrideView(StrictCapitalCallOverride item) {
        return new StrictCapitalCallOverrideView(
                item.getCode(),
                item.getLabel(),
                item.getChecksum(),
                Integer.toString(item.getPriority()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.valueOf(item.isActive()),
                Text.truncate(item.getSegment(), 120),
                String.valueOf(item.isPinned()),
                Integer.toString(item.getEndsAt()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StrictCapitalCallOverrideView> toStrictCapitalCallOverrideViews(List<StrictCapitalCallOverride> items) {
        List<StrictCapitalCallOverrideView> views = new ArrayList<>();
        for (StrictCapitalCallOverride item : items) {
            views.add(toStrictCapitalCallOverrideView(item));
        }
        return views;
    }

    public static double sumStrictCapitalCallOverrideView(StrictCapitalCallOverrideView view) {
        int parsedPriority = Integer.parseInt(view.priority());
        double parsedBudget = Double.parseDouble(view.budget());
        int parsedEndsAt = Integer.parseInt(view.endsAtText());
        return (double) parsedPriority + parsedBudget + (double) parsedEndsAt;
    }
}
