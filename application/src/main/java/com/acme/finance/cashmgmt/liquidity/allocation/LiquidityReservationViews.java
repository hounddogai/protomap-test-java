package com.acme.finance.cashmgmt.liquidity.allocation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LiquidityReservationViews {
    private LiquidityReservationViews() {}

    public static LiquidityReservationView toLiquidityReservationView(LiquidityReservation item) {
        return new LiquidityReservationView(
                item.getCode(),
                Text.truncate(item.getTitle(), 40),
                item.getOwnerId(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.valueOf(item.isArchived()),
                item.getExternalRef(),
                Integer.toString(item.getDurationMinutes()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LiquidityReservationView> toLiquidityReservationViews(List<LiquidityReservation> items) {
        List<LiquidityReservationView> views = new ArrayList<>();
        for (LiquidityReservation item : items) {
            views.add(toLiquidityReservationView(item));
        }
        return views;
    }

    public static double sumLiquidityReservationView(LiquidityReservationView view) {
        double parsedBudget = Double.parseDouble(view.budget());
        double parsedScore = Double.parseDouble(view.score());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        return parsedBudget + parsedScore + (double) parsedDurationMinutes;
    }
}
