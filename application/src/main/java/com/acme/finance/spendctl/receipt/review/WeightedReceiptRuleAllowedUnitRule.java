package com.acme.finance.spendctl.receipt.review;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record WeightedReceiptRuleAllowedUnitRule(List<String> allowed) implements WeightedReceiptRuleRule {
    @Override
    public List<String> check(WeightedReceiptRule item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getUnit()))) {
            return new ArrayList<>(List.of(String.format("unit %s is too long", item.getUnit())));
        }
        return new ArrayList<>();
    }
}
