package com.acme.finance.spendctl.spendlimit.target;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SpendLimitRecordViews {
    private SpendLimitRecordViews() {}

    public static SpendLimitRecordView toSpendLimitRecordView(SpendLimitRecord item) {
        return new SpendLimitRecordView(
                Text.truncate(item.getCode(), 40),
                item.getTitle(),
                item.getSummary(),
                String.valueOf(item.isActive()),
                item.getPhone(),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SpendLimitRecordView> toSpendLimitRecordViews(List<SpendLimitRecord> items) {
        List<SpendLimitRecordView> views = new ArrayList<>();
        for (SpendLimitRecord item : items) {
            views.add(toSpendLimitRecordView(item));
        }
        return views;
    }

    public static double sumSpendLimitRecordView(SpendLimitRecordView view) {
        double parsedAmount = Double.parseDouble(view.amount());
        return parsedAmount;
    }
}
