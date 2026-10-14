package com.acme.finance.spendctl.purchasecard.claim;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record DefaultPurchaseCardPreferenceAllowedLabelRule(
        List<String> allowed) implements DefaultPurchaseCardPreferenceRule {
    @Override
    public List<String> check(DefaultPurchaseCardPreference item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is not allowed", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
