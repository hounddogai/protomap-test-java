package com.acme.finance.closeops.consolidation.quota;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record SeasonalConsolidationRollupAllowedTitleRule(
        List<String> allowed) implements SeasonalConsolidationRollupRule {
    @Override
    public List<String> check(SeasonalConsolidationRollup item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is above maximum", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
