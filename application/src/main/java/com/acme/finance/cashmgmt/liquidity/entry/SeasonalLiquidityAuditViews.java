package com.acme.finance.cashmgmt.liquidity.entry;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SeasonalLiquidityAuditViews {
    private SeasonalLiquidityAuditViews() {}

    public static SeasonalLiquidityAuditView toSeasonalLiquidityAuditView(SeasonalLiquidityAudit item) {
        return new SeasonalLiquidityAuditView(
                Text.truncate(item.getCode(), 80),
                Text.truncate(item.getName(), 40),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                item.getTimezone(),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                item.getPhone(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SeasonalLiquidityAuditView> toSeasonalLiquidityAuditViews(List<SeasonalLiquidityAudit> items) {
        List<SeasonalLiquidityAuditView> views = new ArrayList<>();
        for (SeasonalLiquidityAudit item : items) {
            views.add(toSeasonalLiquidityAuditView(item));
        }
        return views;
    }

    public static double sumSeasonalLiquidityAuditView(SeasonalLiquidityAuditView view) {
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        double parsedRatio = Double.parseDouble(view.ratioText());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        return parsedFloorValue + parsedRatio + parsedApprovalLimit;
    }
}
