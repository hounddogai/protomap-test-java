package com.acme.finance.taxops.taxreturn.template;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TaxReturnTemplateViews {
    private TaxReturnTemplateViews() {}

    public static TaxReturnTemplateView toTaxReturnTemplateView(TaxReturnTemplate item) {
        return new TaxReturnTemplateView(
                Text.truncate(item.getCode(), 80),
                item.getTitle(),
                Integer.toString(item.getVersion()),
                Integer.toString(item.getSequence()),
                item.getCostCenter(),
                item.getCurrency(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TaxReturnTemplateView> toTaxReturnTemplateViews(List<TaxReturnTemplate> items) {
        List<TaxReturnTemplateView> views = new ArrayList<>();
        for (TaxReturnTemplate item : items) {
            views.add(toTaxReturnTemplateView(item));
        }
        return views;
    }

    public static double sumTaxReturnTemplateView(TaxReturnTemplateView view) {
        int parsedVersion = Integer.parseInt(view.version());
        int parsedSequence = Integer.parseInt(view.sequence());
        return (double) parsedVersion + (double) parsedSequence;
    }
}
