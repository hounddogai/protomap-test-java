package com.acme.finance.leasing.renewal.renewalpolicy;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RenewalBundleViews {
    private RenewalBundleViews() {}

    public static RenewalBundleView toRenewalBundleView(RenewalBundle item) {
        return new RenewalBundleView(
                Text.truncate(item.getCode(), 64),
                item.getName(),
                item.getLedgerCode(),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.valueOf(item.isPinned()),
                item.getCategory(),
                Integer.toString(item.getStartsAt()),
                item.getCountry(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RenewalBundleView> toRenewalBundleViews(List<RenewalBundle> items) {
        List<RenewalBundleView> views = new ArrayList<>();
        for (RenewalBundle item : items) {
            views.add(toRenewalBundleView(item));
        }
        return views;
    }

    public static double sumRenewalBundleView(RenewalBundleView view) {
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        int parsedStartsAt = Integer.parseInt(view.startsAtText());
        return parsedTaxRate + (double) parsedStartsAt;
    }
}
