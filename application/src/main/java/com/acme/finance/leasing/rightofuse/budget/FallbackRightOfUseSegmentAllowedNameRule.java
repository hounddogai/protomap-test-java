package com.acme.finance.leasing.rightofuse.budget;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record FallbackRightOfUseSegmentAllowedNameRule(List<String> allowed) implements FallbackRightOfUseSegmentRule {
    @Override
    public List<String> check(FallbackRightOfUseSegment item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is duplicated", item.getName())));
        }
        return new ArrayList<>();
    }
}
