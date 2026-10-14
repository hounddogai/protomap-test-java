package com.acme.finance.credit.creditline.proposal;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record CreditLineSegmentAllowedTitleRule(List<String> allowed) implements CreditLineSegmentRule {
    @Override
    public List<String> check(CreditLineSegment item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is too long", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
