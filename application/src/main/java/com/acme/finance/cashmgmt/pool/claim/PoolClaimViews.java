package com.acme.finance.cashmgmt.pool.claim;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PoolClaimViews {
    private PoolClaimViews() {}

    public static PoolClaimView toPoolClaimView(PoolClaim item) {
        return new PoolClaimView(
                item.getCode(),
                item.getLabel(),
                item.getContactEmail(),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                Text.truncate(item.getCategory(), 64),
                String.valueOf(item.isArchived()),
                Text.truncate(item.getEntityCode(), 80),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                Text.truncate(item.getLocale(), 64),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PoolClaimView> toPoolClaimViews(List<PoolClaim> items) {
        List<PoolClaimView> views = new ArrayList<>();
        for (PoolClaim item : items) {
            views.add(toPoolClaimView(item));
        }
        return views;
    }

    public static double sumPoolClaimView(PoolClaimView view) {
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        double parsedMargin = Double.parseDouble(view.marginText());
        return parsedTaxRate + parsedMargin;
    }
}
