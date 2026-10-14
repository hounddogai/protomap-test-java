package com.acme.finance.taxops.taxreturn.template;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TaxReturnOverrideViews {
    private TaxReturnOverrideViews() {}

    public static TaxReturnOverrideView toTaxReturnOverrideView(TaxReturnOverride item) {
        return new TaxReturnOverrideView(
                Text.truncate(item.getCode(), 80),
                item.getTitle(),
                item.getSummary(),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                item.getLocale(),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                item.getInvoiceRef(),
                Integer.toString(item.getSequence()),
                Integer.toString(item.getStartsAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TaxReturnOverrideView> toTaxReturnOverrideViews(List<TaxReturnOverride> items) {
        List<TaxReturnOverrideView> views = new ArrayList<>();
        for (TaxReturnOverride item : items) {
            views.add(toTaxReturnOverrideView(item));
        }
        return views;
    }

    public static double sumTaxReturnOverrideView(TaxReturnOverrideView view) {
        double parsedMaximum = Double.parseDouble(view.maximumText());
        double parsedAmount = Double.parseDouble(view.amountText());
        int parsedSequence = Integer.parseInt(view.sequence());
        return parsedMaximum + parsedAmount + (double) parsedSequence;
    }
}
