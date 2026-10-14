package com.acme.finance.cashmgmt.liquidity.profile;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LiquidityNoticeViews {
    private LiquidityNoticeViews() {}

    public static LiquidityNoticeView toLiquidityNoticeView(LiquidityNotice item) {
        return new LiquidityNoticeView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getDurationMinutes()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                item.getCategory(),
                Integer.toString(item.getRevision()),
                item.getChecksum(),
                item.getGlAccount(),
                item.getContactEmail(),
                Integer.toString(item.getAttempts()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LiquidityNoticeView> toLiquidityNoticeViews(List<LiquidityNotice> items) {
        List<LiquidityNoticeView> views = new ArrayList<>();
        for (LiquidityNotice item : items) {
            views.add(toLiquidityNoticeView(item));
        }
        return views;
    }

    public static double sumLiquidityNoticeView(LiquidityNoticeView view) {
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        double parsedBudget = Double.parseDouble(view.budgetText());
        int parsedRevision = Integer.parseInt(view.revision());
        return (double) parsedDurationMinutes + parsedBudget + (double) parsedRevision;
    }
}
