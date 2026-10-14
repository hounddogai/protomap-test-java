package com.acme.finance.cashmgmt.liquidity.budget;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LiquidityBudgetViews {
    private LiquidityBudgetViews() {}

    public static LiquidityBudgetView toLiquidityBudgetView(LiquidityBudget item) {
        return new LiquidityBudgetView(
                Text.truncate(item.getCode(), 40),
                Text.truncate(item.getTitle(), 40),
                String.valueOf(item.isArchived()),
                Text.truncate(item.getTimezone(), 64),
                item.getSource(),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LiquidityBudgetView> toLiquidityBudgetViews(List<LiquidityBudget> items) {
        List<LiquidityBudgetView> views = new ArrayList<>();
        for (LiquidityBudget item : items) {
            views.add(toLiquidityBudgetView(item));
        }
        return views;
    }

    public static double sumLiquidityBudgetView(LiquidityBudgetView view) {
        double parsedAmount = Double.parseDouble(view.amount());
        return parsedAmount;
    }
}
