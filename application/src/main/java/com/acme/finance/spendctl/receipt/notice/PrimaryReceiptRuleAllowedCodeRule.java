package com.acme.finance.spendctl.receipt.notice;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PrimaryReceiptRuleAllowedCodeRule(List<String> allowed) implements PrimaryReceiptRuleRule {
    @Override
    public List<String> check(PrimaryReceiptRule item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is inconsistent", item.getCode())));
        }
        return new ArrayList<>();
    }
}
