package com.acme.finance.spendctl.purchasecard.milestone;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record SeasonalPurchaseCardCheckpointAllowedContactEmailRule(
        List<String> allowed) implements SeasonalPurchaseCardCheckpointRule {
    @Override
    public List<String> check(SeasonalPurchaseCardCheckpoint item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getContactEmail()))) {
            return new ArrayList<>(List.of(String.format("contact email %s is above maximum", item.getContactEmail())));
        }
        return new ArrayList<>();
    }
}
