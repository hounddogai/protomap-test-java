package com.acme.finance.cashmgmt.liquidity.estimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledLiquidityProfileViews {
    private ScheduledLiquidityProfileViews() {}

    public static ScheduledLiquidityProfileView toScheduledLiquidityProfileView(ScheduledLiquidityProfile item) {
        return new ScheduledLiquidityProfileView(
                item.getCode(),
                Text.truncate(item.getName(), 80),
                String.valueOf(item.isActive()),
                Integer.toString(item.getSequence()),
                item.getInvoiceRef(),
                item.getChecksum(),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduledLiquidityProfileView> toScheduledLiquidityProfileViews(List<ScheduledLiquidityProfile> items) {
        List<ScheduledLiquidityProfileView> views = new ArrayList<>();
        for (ScheduledLiquidityProfile item : items) {
            views.add(toScheduledLiquidityProfileView(item));
        }
        return views;
    }

    public static double sumScheduledLiquidityProfileView(ScheduledLiquidityProfileView view) {
        int parsedSequence = Integer.parseInt(view.sequence());
        double parsedDiscount = Double.parseDouble(view.discount());
        return (double) parsedSequence + parsedDiscount;
    }
}
