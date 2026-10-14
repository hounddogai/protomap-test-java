package com.acme.finance.spendctl.purchasecard.cardscore;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record BatchedPurchaseCardAssignmentAllowedCodeRule(
        List<String> allowed) implements BatchedPurchaseCardAssignmentRule {
    @Override
    public List<String> check(BatchedPurchaseCardAssignment item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is inconsistent", item.getCode())));
        }
        return new ArrayList<>();
    }
}
