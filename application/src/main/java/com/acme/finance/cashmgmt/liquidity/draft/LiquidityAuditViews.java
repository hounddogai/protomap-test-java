package com.acme.finance.cashmgmt.liquidity.draft;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LiquidityAuditViews {
    private LiquidityAuditViews() {}

    public static LiquidityAuditView toLiquidityAuditView(LiquidityAudit item) {
        return new LiquidityAuditView(
                item.getCode(),
                Text.truncate(item.getLabel(), 120),
                item.getTimezone(),
                item.getEntityCode(),
                Integer.toString(item.getValueDate()),
                item.getPhone(),
                Integer.toString(item.getWindowDays()),
                item.getCounterparty(),
                Text.truncate(item.getCostCenter(), 80),
                Integer.toString(item.getQuantity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LiquidityAuditView> toLiquidityAuditViews(List<LiquidityAudit> items) {
        List<LiquidityAuditView> views = new ArrayList<>();
        for (LiquidityAudit item : items) {
            views.add(toLiquidityAuditView(item));
        }
        return views;
    }

    public static double sumLiquidityAuditView(LiquidityAuditView view) {
        int parsedValueDate = Integer.parseInt(view.valueDate());
        int parsedWindowDays = Integer.parseInt(view.windowDaysText());
        int parsedQuantity = Integer.parseInt(view.quantity());
        return (double) parsedValueDate + (double) parsedWindowDays + (double) parsedQuantity;
    }
}
