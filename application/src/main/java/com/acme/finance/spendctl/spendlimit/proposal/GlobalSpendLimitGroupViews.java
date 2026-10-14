package com.acme.finance.spendctl.spendlimit.proposal;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalSpendLimitGroupViews {
    private GlobalSpendLimitGroupViews() {}

    public static GlobalSpendLimitGroupView toGlobalSpendLimitGroupView(GlobalSpendLimitGroup item) {
        return new GlobalSpendLimitGroupView(
                item.getCode(),
                Text.truncate(item.getLabel(), 80),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                Integer.toString(item.getGraceDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalSpendLimitGroupView> toGlobalSpendLimitGroupViews(List<GlobalSpendLimitGroup> items) {
        List<GlobalSpendLimitGroupView> views = new ArrayList<>();
        for (GlobalSpendLimitGroup item : items) {
            views.add(toGlobalSpendLimitGroupView(item));
        }
        return views;
    }

    public static double sumGlobalSpendLimitGroupView(GlobalSpendLimitGroupView view) {
        double parsedExposure = Double.parseDouble(view.exposure());
        double parsedMinimum = Double.parseDouble(view.minimum());
        int parsedGraceDays = Integer.parseInt(view.graceDaysText());
        return parsedExposure + parsedMinimum + (double) parsedGraceDays;
    }
}
