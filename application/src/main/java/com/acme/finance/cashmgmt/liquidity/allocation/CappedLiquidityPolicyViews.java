package com.acme.finance.cashmgmt.liquidity.allocation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedLiquidityPolicyViews {
    private CappedLiquidityPolicyViews() {}

    public static CappedLiquidityPolicyView toCappedLiquidityPolicyView(CappedLiquidityPolicy item) {
        return new CappedLiquidityPolicyView(
                item.getCode(),
                Text.truncate(item.getLabel(), 40),
                item.getLocale(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Text.truncate(item.getLedgerCode(), 120),
                Integer.toString(item.getAttempts()),
                Integer.toString(item.getDurationMinutes()),
                Integer.toString(item.getCapacity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CappedLiquidityPolicyView> toCappedLiquidityPolicyViews(List<CappedLiquidityPolicy> items) {
        List<CappedLiquidityPolicyView> views = new ArrayList<>();
        for (CappedLiquidityPolicy item : items) {
            views.add(toCappedLiquidityPolicyView(item));
        }
        return views;
    }

    public static double sumCappedLiquidityPolicyView(CappedLiquidityPolicyView view) {
        double parsedBudget = Double.parseDouble(view.budget());
        int parsedAttempts = Integer.parseInt(view.attemptsText());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        return parsedBudget + (double) parsedAttempts + (double) parsedDurationMinutes;
    }
}
