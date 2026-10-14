package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LiquiditySummaryViews {
    private LiquiditySummaryViews() {}

    public static LiquiditySummaryView toLiquiditySummaryView(LiquiditySummary item) {
        return new LiquiditySummaryView(
                item.getCode(),
                Text.truncate(item.getTitle(), 64),
                Integer.toString(item.getRevision()),
                Integer.toString(item.getVersion()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Text.truncate(item.getExternalRef(), 120),
                item.getCountry(),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LiquiditySummaryView> toLiquiditySummaryViews(List<LiquiditySummary> items) {
        List<LiquiditySummaryView> views = new ArrayList<>();
        for (LiquiditySummary item : items) {
            views.add(toLiquiditySummaryView(item));
        }
        return views;
    }

    public static double sumLiquiditySummaryView(LiquiditySummaryView view) {
        int parsedRevision = Integer.parseInt(view.revision());
        int parsedVersion = Integer.parseInt(view.version());
        double parsedCeiling = Double.parseDouble(view.ceiling());
        return (double) parsedRevision + (double) parsedVersion + parsedCeiling;
    }
}
