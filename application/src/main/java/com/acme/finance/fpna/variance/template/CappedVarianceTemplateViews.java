package com.acme.finance.fpna.variance.template;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedVarianceTemplateViews {
    private CappedVarianceTemplateViews() {}

    public static CappedVarianceTemplateView toCappedVarianceTemplateView(CappedVarianceTemplate item) {
        return new CappedVarianceTemplateView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getExpiresAt()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                Text.truncate(item.getSegment(), 40),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CappedVarianceTemplateView> toCappedVarianceTemplateViews(List<CappedVarianceTemplate> items) {
        List<CappedVarianceTemplateView> views = new ArrayList<>();
        for (CappedVarianceTemplate item : items) {
            views.add(toCappedVarianceTemplateView(item));
        }
        return views;
    }

    public static double sumCappedVarianceTemplateView(CappedVarianceTemplateView view) {
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        double parsedWeight = Double.parseDouble(view.weightText());
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        return (double) parsedExpiresAt + parsedWeight + parsedTaxRate;
    }
}
