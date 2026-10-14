package com.acme.finance.fpna.variance.variancedraft;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record FallbackVarianceDraftAllowedTitleRule(List<String> allowed) implements FallbackVarianceDraftRule {
    @Override
    public List<String> check(FallbackVarianceDraft item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is stale", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
