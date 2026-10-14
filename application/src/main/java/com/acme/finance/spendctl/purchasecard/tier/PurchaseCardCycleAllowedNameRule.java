package com.acme.finance.spendctl.purchasecard.tier;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PurchaseCardCycleAllowedNameRule(List<String> allowed) implements PurchaseCardCycleRule {
    @Override
    public List<String> check(PurchaseCardCycle item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is not allowed", item.getName())));
        }
        return new ArrayList<>();
    }
}
