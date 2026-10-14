package com.acme.finance.spendctl.receipt.review;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record AdaptiveReceiptClaimAllowedLabelRule(List<String> allowed) implements AdaptiveReceiptClaimRule {
    @Override
    public List<String> check(AdaptiveReceiptClaim item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is unknown", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
