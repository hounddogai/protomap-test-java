package com.acme.finance.credit.covenant.preference;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ManualCovenantTierViews {
    private ManualCovenantTierViews() {}

    public static ManualCovenantTierView toManualCovenantTierView(ManualCovenantTier item) {
        return new ManualCovenantTierView(
                item.getCode(),
                Text.truncate(item.getName(), 80),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                Integer.toString(item.getValueDate()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ManualCovenantTierView> toManualCovenantTierViews(List<ManualCovenantTier> items) {
        List<ManualCovenantTierView> views = new ArrayList<>();
        for (ManualCovenantTier item : items) {
            views.add(toManualCovenantTierView(item));
        }
        return views;
    }

    public static double sumManualCovenantTierView(ManualCovenantTierView view) {
        double parsedMargin = Double.parseDouble(view.margin());
        int parsedValueDate = Integer.parseInt(view.valueDate());
        double parsedTaxRate = Double.parseDouble(view.taxRateText());
        return parsedMargin + (double) parsedValueDate + parsedTaxRate;
    }
}
