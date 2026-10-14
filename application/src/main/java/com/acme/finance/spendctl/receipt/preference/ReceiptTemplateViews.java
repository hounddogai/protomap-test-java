package com.acme.finance.spendctl.receipt.preference;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ReceiptTemplateViews {
    private ReceiptTemplateViews() {}

    public static ReceiptTemplateView toReceiptTemplateView(ReceiptTemplate item) {
        return new ReceiptTemplateView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getRevision()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                Text.truncate(item.getCounterparty(), 80),
                item.getLocale(),
                Integer.toString(item.getRetries()),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Integer.toString(item.getQuantity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ReceiptTemplateView> toReceiptTemplateViews(List<ReceiptTemplate> items) {
        List<ReceiptTemplateView> views = new ArrayList<>();
        for (ReceiptTemplate item : items) {
            views.add(toReceiptTemplateView(item));
        }
        return views;
    }

    public static double sumReceiptTemplateView(ReceiptTemplateView view) {
        int parsedRevision = Integer.parseInt(view.revision());
        double parsedCeiling = Double.parseDouble(view.ceiling());
        double parsedMinimum = Double.parseDouble(view.minimumText());
        return (double) parsedRevision + parsedCeiling + parsedMinimum;
    }
}
