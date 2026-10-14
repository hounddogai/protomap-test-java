package com.acme.finance.closeops.periodclose.score;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LegacyPeriodCloseBatchAllowedContactEmailRule(
        List<String> allowed) implements LegacyPeriodCloseBatchRule {
    @Override
    public List<String> check(LegacyPeriodCloseBatch item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getContactEmail()))) {
            return new ArrayList<>(List.of(String.format("contact email %s is unknown", item.getContactEmail())));
        }
        return new ArrayList<>();
    }
}
