package com.acme.finance.spendctl.receipt.rule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ReceiptRuleAllowedUnitRule(List<String> allowed) implements ReceiptRuleRule {
    @Override
    public List<String> check(ReceiptRule item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getUnit()))) {
            return new ArrayList<>(List.of(String.format("unit %s is inconsistent", item.getUnit())));
        }
        return new ArrayList<>();
    }
}
