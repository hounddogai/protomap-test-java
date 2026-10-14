package com.acme.finance.closeops.periodclose.closewindow;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record StrictPeriodCloseBatchAllowedGlAccountRule(List<String> allowed) implements StrictPeriodCloseBatchRule {
    @Override
    public List<String> check(StrictPeriodCloseBatch item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getGlAccount()))) {
            return new ArrayList<>(List.of(String.format("gl account %s is not allowed", item.getGlAccount())));
        }
        return new ArrayList<>();
    }
}
