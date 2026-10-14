package com.acme.finance.closeops.consolidation.target;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ConsolidationTargetAllowedCodeRule(List<String> allowed) implements ConsolidationTargetRule {
    @Override
    public List<String> check(ConsolidationTarget item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is too long", item.getCode())));
        }
        return new ArrayList<>();
    }
}
