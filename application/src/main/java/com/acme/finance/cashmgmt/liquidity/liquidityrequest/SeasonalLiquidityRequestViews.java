package com.acme.finance.cashmgmt.liquidity.liquidityrequest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SeasonalLiquidityRequestViews {
    private SeasonalLiquidityRequestViews() {}

    public static SeasonalLiquidityRequestView toSeasonalLiquidityRequestView(SeasonalLiquidityRequest item) {
        return new SeasonalLiquidityRequestView(
                Text.truncate(item.getCode(), 80),
                item.getTitle(),
                item.getDescription(),
                Integer.toString(item.getUpdatedAt()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                Integer.toString(item.getExpiresAt()),
                item.getCategory(),
                Text.truncate(item.getExternalRef(), 40),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                item.getSummary(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SeasonalLiquidityRequestView> toSeasonalLiquidityRequestViews(List<SeasonalLiquidityRequest> items) {
        List<SeasonalLiquidityRequestView> views = new ArrayList<>();
        for (SeasonalLiquidityRequest item : items) {
            views.add(toSeasonalLiquidityRequestView(item));
        }
        return views;
    }

    public static double sumSeasonalLiquidityRequestView(SeasonalLiquidityRequestView view) {
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        double parsedThreshold = Double.parseDouble(view.threshold());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        return (double) parsedUpdatedAt + parsedThreshold + parsedApprovalLimit;
    }
}
