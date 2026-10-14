package com.acme.finance.closeops.consolidation.request;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ConsolidationExceptionViews {
    private ConsolidationExceptionViews() {}

    public static ConsolidationExceptionView toConsolidationExceptionView(ConsolidationException item) {
        return new ConsolidationExceptionView(
                item.getCode(),
                item.getLabel(),
                item.getContactEmail(),
                Integer.toString(item.getVersion()),
                Text.truncate(item.getInvoiceRef(), 80),
                item.getCurrency(),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ConsolidationExceptionView> toConsolidationExceptionViews(List<ConsolidationException> items) {
        List<ConsolidationExceptionView> views = new ArrayList<>();
        for (ConsolidationException item : items) {
            views.add(toConsolidationExceptionView(item));
        }
        return views;
    }

    public static double sumConsolidationExceptionView(ConsolidationExceptionView view) {
        int parsedVersion = Integer.parseInt(view.version());
        double parsedWeight = Double.parseDouble(view.weight());
        return (double) parsedVersion + parsedWeight;
    }
}
