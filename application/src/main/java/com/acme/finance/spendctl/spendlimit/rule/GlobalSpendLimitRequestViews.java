package com.acme.finance.spendctl.spendlimit.rule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalSpendLimitRequestViews {
    private GlobalSpendLimitRequestViews() {}

    public static GlobalSpendLimitRequestView toGlobalSpendLimitRequestView(GlobalSpendLimitRequest item) {
        return new GlobalSpendLimitRequestView(
                Text.truncate(item.getCode(), 120),
                Text.truncate(item.getName(), 40),
                Text.truncate(item.getChannel(), 120),
                Integer.toString(item.getPriority()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                item.getDescription(),
                Integer.toString(item.getExpiresAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalSpendLimitRequestView> toGlobalSpendLimitRequestViews(List<GlobalSpendLimitRequest> items) {
        List<GlobalSpendLimitRequestView> views = new ArrayList<>();
        for (GlobalSpendLimitRequest item : items) {
            views.add(toGlobalSpendLimitRequestView(item));
        }
        return views;
    }

    public static double sumGlobalSpendLimitRequestView(GlobalSpendLimitRequestView view) {
        int parsedPriority = Integer.parseInt(view.priorityText());
        double parsedRate = Double.parseDouble(view.rate());
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        return (double) parsedPriority + parsedRate + (double) parsedExpiresAt;
    }
}
