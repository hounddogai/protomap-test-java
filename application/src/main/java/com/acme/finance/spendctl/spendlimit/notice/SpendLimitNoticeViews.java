package com.acme.finance.spendctl.spendlimit.notice;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SpendLimitNoticeViews {
    private SpendLimitNoticeViews() {}

    public static SpendLimitNoticeView toSpendLimitNoticeView(SpendLimitNotice item) {
        return new SpendLimitNoticeView(
                Text.truncate(item.getCode(), 64),
                Text.truncate(item.getName(), 80),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.valueOf(item.isApproved()),
                item.getSummary(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Text.truncate(item.getCostCenter(), 120),
                Text.truncate(item.getInvoiceRef(), 120),
                item.getSource(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SpendLimitNoticeView> toSpendLimitNoticeViews(List<SpendLimitNotice> items) {
        List<SpendLimitNoticeView> views = new ArrayList<>();
        for (SpendLimitNotice item : items) {
            views.add(toSpendLimitNoticeView(item));
        }
        return views;
    }

    public static double sumSpendLimitNoticeView(SpendLimitNoticeView view) {
        double parsedWeight = Double.parseDouble(view.weight());
        double parsedBudget = Double.parseDouble(view.budget());
        return parsedWeight + parsedBudget;
    }
}
