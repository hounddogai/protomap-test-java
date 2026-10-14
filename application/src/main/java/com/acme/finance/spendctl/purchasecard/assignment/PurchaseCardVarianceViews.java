package com.acme.finance.spendctl.purchasecard.assignment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PurchaseCardVarianceViews {
    private PurchaseCardVarianceViews() {}

    public static PurchaseCardVarianceView toPurchaseCardVarianceView(PurchaseCardVariance item) {
        return new PurchaseCardVarianceView(
                item.getCode(),
                Text.truncate(item.getLabel(), 120),
                Text.truncate(item.getUnit(), 64),
                item.getGlAccount(),
                Integer.toString(item.getTenorDays()),
                Integer.toString(item.getVersion()),
                Integer.toString(item.getStartsAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PurchaseCardVarianceView> toPurchaseCardVarianceViews(List<PurchaseCardVariance> items) {
        List<PurchaseCardVarianceView> views = new ArrayList<>();
        for (PurchaseCardVariance item : items) {
            views.add(toPurchaseCardVarianceView(item));
        }
        return views;
    }

    public static double sumPurchaseCardVarianceView(PurchaseCardVarianceView view) {
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        int parsedVersion = Integer.parseInt(view.version());
        int parsedStartsAt = Integer.parseInt(view.startsAtText());
        return (double) parsedTenorDays + (double) parsedVersion + (double) parsedStartsAt;
    }
}
