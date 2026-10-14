package com.acme.finance.investor.capitalcall.callcycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalCapitalCallCycleViews {
    private RegionalCapitalCallCycleViews() {}

    public static RegionalCapitalCallCycleView toRegionalCapitalCallCycleView(RegionalCapitalCallCycle item) {
        return new RegionalCapitalCallCycleView(
                item.getCode(),
                Text.truncate(item.getName(), 40),
                String.valueOf(item.isApproved()),
                Integer.toString(item.getCreatedAt()),
                Text.truncate(item.getReviewer(), 64),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RegionalCapitalCallCycleView> toRegionalCapitalCallCycleViews(List<RegionalCapitalCallCycle> items) {
        List<RegionalCapitalCallCycleView> views = new ArrayList<>();
        for (RegionalCapitalCallCycle item : items) {
            views.add(toRegionalCapitalCallCycleView(item));
        }
        return views;
    }

    public static double sumRegionalCapitalCallCycleView(RegionalCapitalCallCycleView view) {
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        return (double) parsedCreatedAt;
    }
}
