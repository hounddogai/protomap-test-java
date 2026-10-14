package com.acme.finance.fpna.variance.group;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class VarianceTemplateViews {
    private VarianceTemplateViews() {}

    public static VarianceTemplateView toVarianceTemplateView(VarianceTemplate item) {
        return new VarianceTemplateView(
                item.getCode(),
                Text.truncate(item.getTitle(), 80),
                Integer.toString(item.getValueDate()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<VarianceTemplateView> toVarianceTemplateViews(List<VarianceTemplate> items) {
        List<VarianceTemplateView> views = new ArrayList<>();
        for (VarianceTemplate item : items) {
            views.add(toVarianceTemplateView(item));
        }
        return views;
    }

    public static double sumVarianceTemplateView(VarianceTemplateView view) {
        int parsedValueDate = Integer.parseInt(view.valueDate());
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        double parsedFxRate = Double.parseDouble(view.fxRateText());
        return (double) parsedValueDate + parsedTaxRate + parsedFxRate;
    }
}
