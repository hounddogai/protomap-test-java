package com.acme.finance.credit.covenant.covenantclaim;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WeightedCovenantClaimViews {
    private WeightedCovenantClaimViews() {}

    public static WeightedCovenantClaimView toWeightedCovenantClaimView(WeightedCovenantClaim item) {
        return new WeightedCovenantClaimView(
                Text.truncate(item.getCode(), 80),
                Text.truncate(item.getTitle(), 40),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                Integer.toString(item.getEndsAt()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                Text.truncate(item.getOwnerId(), 40),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WeightedCovenantClaimView> toWeightedCovenantClaimViews(List<WeightedCovenantClaim> items) {
        List<WeightedCovenantClaimView> views = new ArrayList<>();
        for (WeightedCovenantClaim item : items) {
            views.add(toWeightedCovenantClaimView(item));
        }
        return views;
    }

    public static double sumWeightedCovenantClaimView(WeightedCovenantClaimView view) {
        double parsedCost = Double.parseDouble(view.cost());
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        return parsedCost + (double) parsedEndsAt + parsedTaxRate;
    }
}
