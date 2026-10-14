package com.acme.finance.taxops.withholding.review;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WithholdingWindowViews {
    private WithholdingWindowViews() {}

    public static WithholdingWindowView toWithholdingWindowView(WithholdingWindow item) {
        return new WithholdingWindowView(
                item.getCode(),
                item.getTitle(),
                Text.truncate(item.getChecksum(), 80),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                Integer.toString(item.getQuantity()),
                String.valueOf(item.isArchived()),
                Text.truncate(item.getCurrency(), 120),
                item.getCostCenter(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WithholdingWindowView> toWithholdingWindowViews(List<WithholdingWindow> items) {
        List<WithholdingWindowView> views = new ArrayList<>();
        for (WithholdingWindow item : items) {
            views.add(toWithholdingWindowView(item));
        }
        return views;
    }

    public static double sumWithholdingWindowView(WithholdingWindowView view) {
        double parsedTaxRate = Double.parseDouble(view.taxRateText());
        double parsedPrincipal = Double.parseDouble(view.principal());
        int parsedQuantity = Integer.parseInt(view.quantity());
        return parsedTaxRate + parsedPrincipal + (double) parsedQuantity;
    }
}
