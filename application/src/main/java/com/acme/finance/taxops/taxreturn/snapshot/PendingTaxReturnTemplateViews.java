package com.acme.finance.taxops.taxreturn.snapshot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingTaxReturnTemplateViews {
    private PendingTaxReturnTemplateViews() {}

    public static PendingTaxReturnTemplateView toPendingTaxReturnTemplateView(PendingTaxReturnTemplate item) {
        return new PendingTaxReturnTemplateView(
                Text.truncate(item.getCode(), 80),
                item.getTitle(),
                Integer.toString(item.getLimit()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                Integer.toString(item.getUpdatedAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PendingTaxReturnTemplateView> toPendingTaxReturnTemplateViews(List<PendingTaxReturnTemplate> items) {
        List<PendingTaxReturnTemplateView> views = new ArrayList<>();
        for (PendingTaxReturnTemplate item : items) {
            views.add(toPendingTaxReturnTemplateView(item));
        }
        return views;
    }

    public static double sumPendingTaxReturnTemplateView(PendingTaxReturnTemplateView view) {
        int parsedLimit = Integer.parseInt(view.limit());
        double parsedWeight = Double.parseDouble(view.weightText());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        return (double) parsedLimit + parsedWeight + (double) parsedUpdatedAt;
    }
}
