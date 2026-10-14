package com.acme.finance.cashmgmt.pool.slot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PoolDigestViews {
    private PoolDigestViews() {}

    public static PoolDigestView toPoolDigestView(PoolDigest item) {
        return new PoolDigestView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                Text.truncate(item.getNotes(), 40),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Integer.toString(item.getQuantity()),
                item.getReviewer(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PoolDigestView> toPoolDigestViews(List<PoolDigest> items) {
        List<PoolDigestView> views = new ArrayList<>();
        for (PoolDigest item : items) {
            views.add(toPoolDigestView(item));
        }
        return views;
    }

    public static double sumPoolDigestView(PoolDigestView view) {
        double parsedCeiling = Double.parseDouble(view.ceiling());
        double parsedBudget = Double.parseDouble(view.budgetText());
        int parsedQuantity = Integer.parseInt(view.quantity());
        return parsedCeiling + parsedBudget + (double) parsedQuantity;
    }
}
