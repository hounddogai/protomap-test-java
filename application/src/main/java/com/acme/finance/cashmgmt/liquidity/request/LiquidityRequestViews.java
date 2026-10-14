package com.acme.finance.cashmgmt.liquidity.request;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LiquidityRequestViews {
    private LiquidityRequestViews() {}

    public static LiquidityRequestView toLiquidityRequestView(LiquidityRequest item) {
        return new LiquidityRequestView(
                item.getCode(),
                Text.truncate(item.getLabel(), 40),
                String.valueOf(item.isPinned()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                Integer.toString(item.getQuantity()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                Integer.toString(item.getTenorDays()),
                Integer.toString(item.getBatchSize()),
                item.getReviewer(),
                Text.truncate(item.getUnit(), 40),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LiquidityRequestView> toLiquidityRequestViews(List<LiquidityRequest> items) {
        List<LiquidityRequestView> views = new ArrayList<>();
        for (LiquidityRequest item : items) {
            views.add(toLiquidityRequestView(item));
        }
        return views;
    }

    public static double sumLiquidityRequestView(LiquidityRequestView view) {
        double parsedExposure = Double.parseDouble(view.exposureText());
        int parsedQuantity = Integer.parseInt(view.quantityText());
        double parsedRatio = Double.parseDouble(view.ratio());
        return parsedExposure + (double) parsedQuantity + parsedRatio;
    }
}
