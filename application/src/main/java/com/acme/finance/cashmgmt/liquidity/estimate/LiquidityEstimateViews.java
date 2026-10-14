package com.acme.finance.cashmgmt.liquidity.estimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LiquidityEstimateViews {
    private LiquidityEstimateViews() {}

    public static LiquidityEstimateView toLiquidityEstimateView(LiquidityEstimate item) {
        return new LiquidityEstimateView(
                item.getCode(),
                Text.truncate(item.getLabel(), 80),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                Integer.toString(item.getAttempts()),
                item.getSource(),
                Integer.toString(item.getWindowDays()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LiquidityEstimateView> toLiquidityEstimateViews(List<LiquidityEstimate> items) {
        List<LiquidityEstimateView> views = new ArrayList<>();
        for (LiquidityEstimate item : items) {
            views.add(toLiquidityEstimateView(item));
        }
        return views;
    }

    public static double sumLiquidityEstimateView(LiquidityEstimateView view) {
        double parsedRate = Double.parseDouble(view.rateText());
        int parsedAttempts = Integer.parseInt(view.attempts());
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        return parsedRate + (double) parsedAttempts + (double) parsedWindowDays;
    }
}
