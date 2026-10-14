package com.acme.finance.spendctl.purchasecard.tier;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PurchaseCardExceptionViews {
    private PurchaseCardExceptionViews() {}

    public static PurchaseCardExceptionView toPurchaseCardExceptionView(PurchaseCardException item) {
        return new PurchaseCardExceptionView(
                Text.truncate(item.getCode(), 64),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.valueOf(item.isArchived()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PurchaseCardExceptionView> toPurchaseCardExceptionViews(List<PurchaseCardException> items) {
        List<PurchaseCardExceptionView> views = new ArrayList<>();
        for (PurchaseCardException item : items) {
            views.add(toPurchaseCardExceptionView(item));
        }
        return views;
    }

    public static double sumPurchaseCardExceptionView(PurchaseCardExceptionView view) {
        double parsedMinimum = Double.parseDouble(view.minimumText());
        return parsedMinimum;
    }
}
