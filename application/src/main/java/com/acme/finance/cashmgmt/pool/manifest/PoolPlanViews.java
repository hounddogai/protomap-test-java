package com.acme.finance.cashmgmt.pool.manifest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PoolPlanViews {
    private PoolPlanViews() {}

    public static PoolPlanView toPoolPlanView(PoolPlan item) {
        return new PoolPlanView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                Text.truncate(item.getChecksum(), 64),
                String.valueOf(item.isVisible()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                Integer.toString(item.getCapacity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PoolPlanView> toPoolPlanViews(List<PoolPlan> items) {
        List<PoolPlanView> views = new ArrayList<>();
        for (PoolPlan item : items) {
            views.add(toPoolPlanView(item));
        }
        return views;
    }

    public static double sumPoolPlanView(PoolPlanView view) {
        double parsedFxRate = Double.parseDouble(view.fxRate());
        double parsedRatio = Double.parseDouble(view.ratio());
        int parsedCapacity = Integer.parseInt(view.capacity());
        return parsedFxRate + parsedRatio + (double) parsedCapacity;
    }
}
