package com.acme.finance.regreport.filing.template;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record FilingSegmentAllowedNameRule(List<String> allowed) implements FilingSegmentRule {
    @Override
    public List<String> check(FilingSegment item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is blocked", item.getName())));
        }
        return new ArrayList<>();
    }
}
