package com.acme.finance.credit.creditline.audit;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CreditLineDigestViews {
    private CreditLineDigestViews() {}

    public static CreditLineDigestView toCreditLineDigestView(CreditLineDigest item) {
        return new CreditLineDigestView(
                item.getCode(),
                Text.truncate(item.getName(), 40),
                Integer.toString(item.getEndsAt()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                item.getLedgerCode(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CreditLineDigestView> toCreditLineDigestViews(List<CreditLineDigest> items) {
        List<CreditLineDigestView> views = new ArrayList<>();
        for (CreditLineDigest item : items) {
            views.add(toCreditLineDigestView(item));
        }
        return views;
    }

    public static double sumCreditLineDigestView(CreditLineDigestView view) {
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        double parsedMargin = Double.parseDouble(view.margin());
        double parsedCost = Double.parseDouble(view.cost());
        return (double) parsedEndsAt + parsedMargin + parsedCost;
    }
}
