package com.acme.finance.taxops.taxreturn.assignment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedTaxReturnBatchViews {
    private CappedTaxReturnBatchViews() {}

    public static CappedTaxReturnBatchView toCappedTaxReturnBatchView(CappedTaxReturnBatch item) {
        return new CappedTaxReturnBatchView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                Text.truncate(item.getGlAccount(), 80),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                Integer.toString(item.getAttempts()),
                item.getLocale(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CappedTaxReturnBatchView> toCappedTaxReturnBatchViews(List<CappedTaxReturnBatch> items) {
        List<CappedTaxReturnBatchView> views = new ArrayList<>();
        for (CappedTaxReturnBatch item : items) {
            views.add(toCappedTaxReturnBatchView(item));
        }
        return views;
    }

    public static double sumCappedTaxReturnBatchView(CappedTaxReturnBatchView view) {
        double parsedMinimum = Double.parseDouble(view.minimum());
        double parsedAmount = Double.parseDouble(view.amount());
        int parsedAttempts = Integer.parseInt(view.attempts());
        return parsedMinimum + parsedAmount + (double) parsedAttempts;
    }
}
