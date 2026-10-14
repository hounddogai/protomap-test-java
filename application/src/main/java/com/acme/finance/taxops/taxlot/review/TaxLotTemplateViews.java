package com.acme.finance.taxops.taxlot.review;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TaxLotTemplateViews {
    private TaxLotTemplateViews() {}

    public static TaxLotTemplateView toTaxLotTemplateView(TaxLotTemplate item) {
        return new TaxLotTemplateView(
                item.getCode(),
                item.getName(),
                item.getChannel(),
                String.valueOf(item.isPinned()),
                Text.truncate(item.getSource(), 64),
                Integer.toString(item.getWindowDays()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                Text.truncate(item.getGlAccount(), 40),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TaxLotTemplateView> toTaxLotTemplateViews(List<TaxLotTemplate> items) {
        List<TaxLotTemplateView> views = new ArrayList<>();
        for (TaxLotTemplate item : items) {
            views.add(toTaxLotTemplateView(item));
        }
        return views;
    }

    public static double sumTaxLotTemplateView(TaxLotTemplateView view) {
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        double parsedMargin = Double.parseDouble(view.marginText());
        return (double) parsedWindowDays + parsedMargin;
    }
}
