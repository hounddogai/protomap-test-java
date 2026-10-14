package com.acme.finance.spendctl.receipt.cycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record WeightedReceiptClaimAllowedCodeRule(List<String> allowed) implements WeightedReceiptClaimRule {
    @Override
    public List<String> check(WeightedReceiptClaim item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is blocked", item.getCode())));
        }
        return new ArrayList<>();
    }
}
