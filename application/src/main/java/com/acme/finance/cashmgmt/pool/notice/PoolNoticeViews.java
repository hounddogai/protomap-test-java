package com.acme.finance.cashmgmt.pool.notice;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PoolNoticeViews {
    private PoolNoticeViews() {}

    public static PoolNoticeView toPoolNoticeView(PoolNotice item) {
        return new PoolNoticeView(
                item.getCode(),
                Text.truncate(item.getLabel(), 64),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                item.getLocale(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Integer.toString(item.getCapacity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PoolNoticeView> toPoolNoticeViews(List<PoolNotice> items) {
        List<PoolNoticeView> views = new ArrayList<>();
        for (PoolNotice item : items) {
            views.add(toPoolNoticeView(item));
        }
        return views;
    }

    public static double sumPoolNoticeView(PoolNoticeView view) {
        double parsedWeight = Double.parseDouble(view.weight());
        double parsedBudget = Double.parseDouble(view.budgetText());
        int parsedCapacity = Integer.parseInt(view.capacity());
        return parsedWeight + parsedBudget + (double) parsedCapacity;
    }
}
