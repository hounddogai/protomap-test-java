package com.acme.finance.cashmgmt.liquidity.liquiditytier;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ManualLiquidityScheduleViews {
    private ManualLiquidityScheduleViews() {}

    public static ManualLiquidityScheduleView toManualLiquidityScheduleView(ManualLiquiditySchedule item) {
        return new ManualLiquidityScheduleView(
                Text.truncate(item.getCode(), 120),
                Text.truncate(item.getTitle(), 80),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                Integer.toString(item.getRetries()),
                Integer.toString(item.getTenorDays()),
                item.getTimezone(),
                Integer.toString(item.getWindowDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ManualLiquidityScheduleView> toManualLiquidityScheduleViews(List<ManualLiquiditySchedule> items) {
        List<ManualLiquidityScheduleView> views = new ArrayList<>();
        for (ManualLiquiditySchedule item : items) {
            views.add(toManualLiquidityScheduleView(item));
        }
        return views;
    }

    public static double sumManualLiquidityScheduleView(ManualLiquidityScheduleView view) {
        double parsedCeiling = Double.parseDouble(view.ceilingText());
        int parsedRetries = Integer.parseInt(view.retries());
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        return parsedCeiling + (double) parsedRetries + (double) parsedTenorDays;
    }
}
