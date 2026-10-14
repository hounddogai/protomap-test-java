package com.acme.finance.closeops.periodclose.digest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PeriodCloseSegmentAllowedTitleRule(List<String> allowed) implements PeriodCloseSegmentRule {
    @Override
    public List<String> check(PeriodCloseSegment item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is above maximum", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
