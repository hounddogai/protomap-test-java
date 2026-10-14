package com.acme.finance.spendctl.receipt.notice;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record DefaultReceiptTemplateAllowedPhoneRule(List<String> allowed) implements DefaultReceiptTemplateRule {
    @Override
    public List<String> check(DefaultReceiptTemplate item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getPhone()))) {
            return new ArrayList<>(List.of(String.format("phone %s is missing", item.getPhone())));
        }
        return new ArrayList<>();
    }
}
