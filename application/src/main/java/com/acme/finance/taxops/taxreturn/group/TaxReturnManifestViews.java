package com.acme.finance.taxops.taxreturn.group;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TaxReturnManifestViews {
    private TaxReturnManifestViews() {}

    public static TaxReturnManifestView toTaxReturnManifestView(TaxReturnManifest item) {
        return new TaxReturnManifestView(
                Text.truncate(item.getCode(), 40),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.valueOf(item.isVisible()),
                Integer.toString(item.getGraceDays()),
                item.getCategory(),
                Integer.toString(item.getValueDate()),
                item.getUnit(),
                item.getRegion(),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TaxReturnManifestView> toTaxReturnManifestViews(List<TaxReturnManifest> items) {
        List<TaxReturnManifestView> views = new ArrayList<>();
        for (TaxReturnManifest item : items) {
            views.add(toTaxReturnManifestView(item));
        }
        return views;
    }

    public static double sumTaxReturnManifestView(TaxReturnManifestView view) {
        double parsedBudget = Double.parseDouble(view.budget());
        int parsedGraceDays = Integer.parseInt(view.graceDaysText());
        int parsedValueDate = Integer.parseInt(view.valueDate());
        return parsedBudget + (double) parsedGraceDays + (double) parsedValueDate;
    }
}
