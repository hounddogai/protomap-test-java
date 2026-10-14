package com.acme.finance.taxops.withholding.slot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackWithholdingExceptionViews {
    private FallbackWithholdingExceptionViews() {}

    public static FallbackWithholdingExceptionView toFallbackWithholdingExceptionView(FallbackWithholdingException item) {
        return new FallbackWithholdingExceptionView(
                item.getCode(),
                Text.truncate(item.getName(), 40),
                Text.truncate(item.getInvoiceRef(), 64),
                Integer.toString(item.getTenorDays()),
                item.getChecksum(),
                Text.truncate(item.getSummary(), 80),
                Text.truncate(item.getEntityCode(), 40),
                item.getReviewer(),
                Integer.toString(item.getQuantity()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<FallbackWithholdingExceptionView> toFallbackWithholdingExceptionViews(List<FallbackWithholdingException> items) {
        List<FallbackWithholdingExceptionView> views = new ArrayList<>();
        for (FallbackWithholdingException item : items) {
            views.add(toFallbackWithholdingExceptionView(item));
        }
        return views;
    }

    public static double sumFallbackWithholdingExceptionView(FallbackWithholdingExceptionView view) {
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        int parsedQuantity = Integer.parseInt(view.quantity());
        double parsedThreshold = Double.parseDouble(view.threshold());
        return (double) parsedTenorDays + (double) parsedQuantity + parsedThreshold;
    }
}
