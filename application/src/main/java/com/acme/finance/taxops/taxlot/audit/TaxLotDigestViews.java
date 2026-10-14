package com.acme.finance.taxops.taxlot.audit;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TaxLotDigestViews {
    private TaxLotDigestViews() {}

    public static TaxLotDigestView toTaxLotDigestView(TaxLotDigest item) {
        return new TaxLotDigestView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getRetries()),
                Text.truncate(item.getTimezone(), 40),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TaxLotDigestView> toTaxLotDigestViews(List<TaxLotDigest> items) {
        List<TaxLotDigestView> views = new ArrayList<>();
        for (TaxLotDigest item : items) {
            views.add(toTaxLotDigestView(item));
        }
        return views;
    }

    public static double sumTaxLotDigestView(TaxLotDigestView view) {
        int parsedRetries = Integer.parseInt(view.retries());
        double parsedMinimum = Double.parseDouble(view.minimum());
        return (double) parsedRetries + parsedMinimum;
    }
}
