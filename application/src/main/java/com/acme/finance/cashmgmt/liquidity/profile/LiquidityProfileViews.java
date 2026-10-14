package com.acme.finance.cashmgmt.liquidity.profile;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LiquidityProfileViews {
    private LiquidityProfileViews() {}

    public static LiquidityProfileView toLiquidityProfileView(LiquidityProfile item) {
        return new LiquidityProfileView(
                Text.truncate(item.getCode(), 80),
                Text.truncate(item.getTitle(), 64),
                item.getFiscalPeriod(),
                Integer.toString(item.getEndsAt()),
                Integer.toString(item.getRevision()),
                item.getGlAccount(),
                String.valueOf(item.isApproved()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LiquidityProfileView> toLiquidityProfileViews(List<LiquidityProfile> items) {
        List<LiquidityProfileView> views = new ArrayList<>();
        for (LiquidityProfile item : items) {
            views.add(toLiquidityProfileView(item));
        }
        return views;
    }

    public static double sumLiquidityProfileView(LiquidityProfileView view) {
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        int parsedRevision = Integer.parseInt(view.revision());
        double parsedExposure = Double.parseDouble(view.exposure());
        return (double) parsedEndsAt + (double) parsedRevision + parsedExposure;
    }
}
