package com.acme.finance.spendctl.spendlimit.milestone;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalSpendLimitRecordViews {
    private GlobalSpendLimitRecordViews() {}

    public static GlobalSpendLimitRecordView toGlobalSpendLimitRecordView(GlobalSpendLimitRecord item) {
        return new GlobalSpendLimitRecordView(
                Text.truncate(item.getCode(), 120),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                Text.truncate(item.getCountry(), 120),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalSpendLimitRecordView> toGlobalSpendLimitRecordViews(List<GlobalSpendLimitRecord> items) {
        List<GlobalSpendLimitRecordView> views = new ArrayList<>();
        for (GlobalSpendLimitRecord item : items) {
            views.add(toGlobalSpendLimitRecordView(item));
        }
        return views;
    }

    public static double sumGlobalSpendLimitRecordView(GlobalSpendLimitRecordView view) {
        double parsedThreshold = Double.parseDouble(view.threshold());
        double parsedBudget = Double.parseDouble(view.budget());
        return parsedThreshold + parsedBudget;
    }
}
