package com.acme.finance.spendctl.purchasecard.bundle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PurchaseCardSlotAllowedCodeRule(List<String> allowed) implements PurchaseCardSlotRule {
    @Override
    public List<String> check(PurchaseCardSlot item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is not allowed", item.getCode())));
        }
        return new ArrayList<>();
    }
}
