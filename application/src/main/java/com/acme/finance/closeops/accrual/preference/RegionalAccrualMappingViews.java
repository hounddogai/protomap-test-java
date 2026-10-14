package com.acme.finance.closeops.accrual.preference;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalAccrualMappingViews {
    private RegionalAccrualMappingViews() {}

    public static RegionalAccrualMappingView toRegionalAccrualMappingView(RegionalAccrualMapping item) {
        return new RegionalAccrualMappingView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                item.getFiscalPeriod(),
                Text.truncate(item.getNotes(), 40),
                item.getCategory(),
                item.getTimezone(),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.valueOf(item.isActive()),
                item.getSummary(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RegionalAccrualMappingView> toRegionalAccrualMappingViews(List<RegionalAccrualMapping> items) {
        List<RegionalAccrualMappingView> views = new ArrayList<>();
        for (RegionalAccrualMapping item : items) {
            views.add(toRegionalAccrualMappingView(item));
        }
        return views;
    }

    public static double sumRegionalAccrualMappingView(RegionalAccrualMappingView view) {
        double parsedRatio = Double.parseDouble(view.ratioText());
        double parsedMaximum = Double.parseDouble(view.maximumText());
        double parsedTaxRate = Double.parseDouble(view.taxRateText());
        return parsedRatio + parsedMaximum + parsedTaxRate;
    }
}
