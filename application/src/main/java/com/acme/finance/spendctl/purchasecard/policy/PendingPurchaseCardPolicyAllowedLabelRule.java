package com.acme.finance.spendctl.purchasecard.policy;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PendingPurchaseCardPolicyAllowedLabelRule(List<String> allowed) implements PendingPurchaseCardPolicyRule {
    @Override
    public List<String> check(PendingPurchaseCardPolicy item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is above maximum", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
