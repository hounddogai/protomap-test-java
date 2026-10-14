package com.acme.finance.spendctl.spendlimit.window;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SpendLimitWindowViews {
    private SpendLimitWindowViews() {}

    public static SpendLimitWindowView toSpendLimitWindowView(SpendLimitWindow item) {
        return new SpendLimitWindowView(
                Text.truncate(item.getCode(), 120),
                item.getLabel(),
                item.getSource(),
                String.valueOf(item.isArchived()),
                Integer.toString(item.getValueDate()),
                String.valueOf(item.isActive()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                item.getSegment(),
                item.getChannel(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SpendLimitWindowView> toSpendLimitWindowViews(List<SpendLimitWindow> items) {
        List<SpendLimitWindowView> views = new ArrayList<>();
        for (SpendLimitWindow item : items) {
            views.add(toSpendLimitWindowView(item));
        }
        return views;
    }

    public static double sumSpendLimitWindowView(SpendLimitWindowView view) {
        int parsedValueDate = Integer.parseInt(view.valueDate());
        double parsedRate = Double.parseDouble(view.rate());
        return (double) parsedValueDate + parsedRate;
    }
}
