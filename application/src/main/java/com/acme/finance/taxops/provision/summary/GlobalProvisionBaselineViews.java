package com.acme.finance.taxops.provision.summary;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalProvisionBaselineViews {
    private GlobalProvisionBaselineViews() {}

    public static GlobalProvisionBaselineView toGlobalProvisionBaselineView(GlobalProvisionBaseline item) {
        return new GlobalProvisionBaselineView(
                Text.truncate(item.getCode(), 40),
                item.getTitle(),
                String.valueOf(item.isPinned()),
                Text.truncate(item.getOwnerId(), 120),
                item.getNotes(),
                Integer.toString(item.getEndsAt()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                item.getCurrency(),
                Text.truncate(item.getLocale(), 40),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalProvisionBaselineView> toGlobalProvisionBaselineViews(List<GlobalProvisionBaseline> items) {
        List<GlobalProvisionBaselineView> views = new ArrayList<>();
        for (GlobalProvisionBaseline item : items) {
            views.add(toGlobalProvisionBaselineView(item));
        }
        return views;
    }

    public static double sumGlobalProvisionBaselineView(GlobalProvisionBaselineView view) {
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        double parsedWeight = Double.parseDouble(view.weight());
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        return (double) parsedEndsAt + parsedWeight + parsedTaxRate;
    }
}
