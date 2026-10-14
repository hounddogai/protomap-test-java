package com.acme.finance.spendctl.purchasecard.snapshot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PurchaseCardDraftAllowedLabelRule(List<String> allowed) implements PurchaseCardDraftRule {
    @Override
    public List<String> check(PurchaseCardDraft item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is above maximum", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
