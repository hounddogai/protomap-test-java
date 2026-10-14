package com.acme.finance.cashmgmt.sweep.sweepnotice;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedSweepTemplateViews {
    private CappedSweepTemplateViews() {}

    public static CappedSweepTemplateView toCappedSweepTemplateView(CappedSweepTemplate item) {
        return new CappedSweepTemplateView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                Integer.toString(item.getCapacity()),
                Text.truncate(item.getExternalRef(), 120),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CappedSweepTemplateView> toCappedSweepTemplateViews(List<CappedSweepTemplate> items) {
        List<CappedSweepTemplateView> views = new ArrayList<>();
        for (CappedSweepTemplate item : items) {
            views.add(toCappedSweepTemplateView(item));
        }
        return views;
    }

    public static double sumCappedSweepTemplateView(CappedSweepTemplateView view) {
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        int parsedCapacity = Integer.parseInt(view.capacity());
        return parsedTaxRate + (double) parsedCapacity;
    }
}
