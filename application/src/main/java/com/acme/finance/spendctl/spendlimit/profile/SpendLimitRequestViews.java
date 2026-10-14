package com.acme.finance.spendctl.spendlimit.profile;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SpendLimitRequestViews {
    private SpendLimitRequestViews() {}

    public static SpendLimitRequestView toSpendLimitRequestView(SpendLimitRequest item) {
        return new SpendLimitRequestView(
                item.getCode(),
                Text.truncate(item.getTitle(), 40),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                Integer.toString(item.getExpiresAt()),
                Text.truncate(item.getPhone(), 64),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SpendLimitRequestView> toSpendLimitRequestViews(List<SpendLimitRequest> items) {
        List<SpendLimitRequestView> views = new ArrayList<>();
        for (SpendLimitRequest item : items) {
            views.add(toSpendLimitRequestView(item));
        }
        return views;
    }

    public static double sumSpendLimitRequestView(SpendLimitRequestView view) {
        double parsedDiscount = Double.parseDouble(view.discountText());
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        return parsedDiscount + (double) parsedExpiresAt;
    }
}
