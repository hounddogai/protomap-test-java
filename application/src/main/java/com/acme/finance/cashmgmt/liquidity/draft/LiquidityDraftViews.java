package com.acme.finance.cashmgmt.liquidity.draft;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LiquidityDraftViews {
    private LiquidityDraftViews() {}

    public static LiquidityDraftView toLiquidityDraftView(LiquidityDraft item) {
        return new LiquidityDraftView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                Text.truncate(item.getChecksum(), 120),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                item.getCategory(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LiquidityDraftView> toLiquidityDraftViews(List<LiquidityDraft> items) {
        List<LiquidityDraftView> views = new ArrayList<>();
        for (LiquidityDraft item : items) {
            views.add(toLiquidityDraftView(item));
        }
        return views;
    }

    public static double sumLiquidityDraftView(LiquidityDraftView view) {
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        double parsedScore = Double.parseDouble(view.score());
        return parsedTaxRate + parsedScore;
    }
}
