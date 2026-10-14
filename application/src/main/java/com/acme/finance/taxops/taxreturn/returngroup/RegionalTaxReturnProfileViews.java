package com.acme.finance.taxops.taxreturn.returngroup;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalTaxReturnProfileViews {
    private RegionalTaxReturnProfileViews() {}

    public static RegionalTaxReturnProfileView toRegionalTaxReturnProfileView(RegionalTaxReturnProfile item) {
        return new RegionalTaxReturnProfileView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                item.getTimezone(),
                Text.truncate(item.getChannel(), 40),
                Integer.toString(item.getCapacity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RegionalTaxReturnProfileView> toRegionalTaxReturnProfileViews(List<RegionalTaxReturnProfile> items) {
        List<RegionalTaxReturnProfileView> views = new ArrayList<>();
        for (RegionalTaxReturnProfile item : items) {
            views.add(toRegionalTaxReturnProfileView(item));
        }
        return views;
    }

    public static double sumRegionalTaxReturnProfileView(RegionalTaxReturnProfileView view) {
        double parsedPrincipal = Double.parseDouble(view.principal());
        double parsedBudget = Double.parseDouble(view.budget());
        double parsedWeight = Double.parseDouble(view.weight());
        return parsedPrincipal + parsedBudget + parsedWeight;
    }
}
