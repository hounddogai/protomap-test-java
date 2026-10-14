package com.acme.finance.closeops.consolidation.snapshot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TieredConsolidationRuleViews {
    private TieredConsolidationRuleViews() {}

    public static TieredConsolidationRuleView toTieredConsolidationRuleView(TieredConsolidationRule item) {
        return new TieredConsolidationRuleView(
                Text.truncate(item.getCode(), 40),
                item.getLabel(),
                String.valueOf(item.isVisible()),
                Integer.toString(item.getCreatedAt()),
                item.getReviewer(),
                item.getChannel(),
                item.getName(),
                item.getPhone(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TieredConsolidationRuleView> toTieredConsolidationRuleViews(List<TieredConsolidationRule> items) {
        List<TieredConsolidationRuleView> views = new ArrayList<>();
        for (TieredConsolidationRule item : items) {
            views.add(toTieredConsolidationRuleView(item));
        }
        return views;
    }

    public static double sumTieredConsolidationRuleView(TieredConsolidationRuleView view) {
        int parsedCreatedAt = Integer.parseInt(view.createdAtText());
        return (double) parsedCreatedAt;
    }
}
