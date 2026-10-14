package com.acme.finance.closeops.elimination.variance;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalEliminationPolicyViews {
    private RegionalEliminationPolicyViews() {}

    public static RegionalEliminationPolicyView toRegionalEliminationPolicyView(RegionalEliminationPolicy item) {
        return new RegionalEliminationPolicyView(
                item.getCode(),
                item.getName(),
                Text.truncate(item.getFiscalPeriod(), 80),
                Integer.toString(item.getCreatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                Integer.toString(item.getGraceDays()),
                Text.truncate(item.getGlAccount(), 80),
                Text.truncate(item.getPhone(), 120),
                item.getCostCenter(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RegionalEliminationPolicyView> toRegionalEliminationPolicyViews(List<RegionalEliminationPolicy> items) {
        List<RegionalEliminationPolicyView> views = new ArrayList<>();
        for (RegionalEliminationPolicy item : items) {
            views.add(toRegionalEliminationPolicyView(item));
        }
        return views;
    }

    public static double sumRegionalEliminationPolicyView(RegionalEliminationPolicyView view) {
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        double parsedDiscount = Double.parseDouble(view.discount());
        int parsedGraceDays = Integer.parseInt(view.graceDaysText());
        return (double) parsedCreatedAt + parsedDiscount + (double) parsedGraceDays;
    }
}
