package com.acme.finance.cashmgmt.liquidity.mapping;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LiquidityMappingViews {
    private LiquidityMappingViews() {}

    public static LiquidityMappingView toLiquidityMappingView(LiquidityMapping item) {
        return new LiquidityMappingView(
                item.getCode(),
                item.getTitle(),
                item.getCostCenter(),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                Text.truncate(item.getExternalRef(), 120),
                item.getNotes(),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LiquidityMappingView> toLiquidityMappingViews(List<LiquidityMapping> items) {
        List<LiquidityMappingView> views = new ArrayList<>();
        for (LiquidityMapping item : items) {
            views.add(toLiquidityMappingView(item));
        }
        return views;
    }

    public static double sumLiquidityMappingView(LiquidityMappingView view) {
        double parsedPrincipal = Double.parseDouble(view.principalText());
        double parsedRatio = Double.parseDouble(view.ratio());
        return parsedPrincipal + parsedRatio;
    }
}
