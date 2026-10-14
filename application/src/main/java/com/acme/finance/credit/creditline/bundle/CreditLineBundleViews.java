package com.acme.finance.credit.creditline.bundle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CreditLineBundleViews {
    private CreditLineBundleViews() {}

    public static CreditLineBundleView toCreditLineBundleView(CreditLineBundle item) {
        return new CreditLineBundleView(
                Text.truncate(item.getCode(), 120),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                Integer.toString(item.getQuantity()),
                Integer.toString(item.getRevision()),
                item.getCategory(),
                item.getExternalRef(),
                Text.truncate(item.getNotes(), 80),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CreditLineBundleView> toCreditLineBundleViews(List<CreditLineBundle> items) {
        List<CreditLineBundleView> views = new ArrayList<>();
        for (CreditLineBundle item : items) {
            views.add(toCreditLineBundleView(item));
        }
        return views;
    }

    public static double sumCreditLineBundleView(CreditLineBundleView view) {
        double parsedExposure = Double.parseDouble(view.exposure());
        int parsedQuantity = Integer.parseInt(view.quantity());
        int parsedRevision = Integer.parseInt(view.revisionText());
        return parsedExposure + (double) parsedQuantity + (double) parsedRevision;
    }
}
