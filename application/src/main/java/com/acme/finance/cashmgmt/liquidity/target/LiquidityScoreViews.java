package com.acme.finance.cashmgmt.liquidity.target;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LiquidityScoreViews {
    private LiquidityScoreViews() {}

    public static LiquidityScoreView toLiquidityScoreView(LiquidityScore item) {
        return new LiquidityScoreView(
                Text.truncate(item.getCode(), 120),
                Text.truncate(item.getName(), 120),
                item.getOwnerId(),
                item.getTitle(),
                Integer.toString(item.getSequence()),
                Integer.toString(item.getAttempts()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LiquidityScoreView> toLiquidityScoreViews(List<LiquidityScore> items) {
        List<LiquidityScoreView> views = new ArrayList<>();
        for (LiquidityScore item : items) {
            views.add(toLiquidityScoreView(item));
        }
        return views;
    }

    public static double sumLiquidityScoreView(LiquidityScoreView view) {
        int parsedSequence = Integer.parseInt(view.sequence());
        int parsedAttempts = Integer.parseInt(view.attempts());
        return (double) parsedSequence + (double) parsedAttempts;
    }
}
