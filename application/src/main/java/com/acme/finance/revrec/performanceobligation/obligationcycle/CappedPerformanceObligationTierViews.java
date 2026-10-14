package com.acme.finance.revrec.performanceobligation.obligationcycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedPerformanceObligationTierViews {
    private CappedPerformanceObligationTierViews() {}

    public static CappedPerformanceObligationTierView toCappedPerformanceObligationTierView(CappedPerformanceObligationTier item) {
        return new CappedPerformanceObligationTierView(
                Text.truncate(item.getCode(), 40),
                Text.truncate(item.getLabel(), 64),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                Integer.toString(item.getValueDate()),
                item.getSummary(),
                Integer.toString(item.getStartsAt()),
                item.getInvoiceRef(),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                Text.truncate(item.getContactEmail(), 80),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CappedPerformanceObligationTierView> toCappedPerformanceObligationTierViews(List<CappedPerformanceObligationTier> items) {
        List<CappedPerformanceObligationTierView> views = new ArrayList<>();
        for (CappedPerformanceObligationTier item : items) {
            views.add(toCappedPerformanceObligationTierView(item));
        }
        return views;
    }

    public static double sumCappedPerformanceObligationTierView(CappedPerformanceObligationTierView view) {
        double parsedMaximum = Double.parseDouble(view.maximumText());
        int parsedValueDate = Integer.parseInt(view.valueDate());
        int parsedStartsAt = Integer.parseInt(view.startsAtText());
        return parsedMaximum + (double) parsedValueDate + (double) parsedStartsAt;
    }
}
