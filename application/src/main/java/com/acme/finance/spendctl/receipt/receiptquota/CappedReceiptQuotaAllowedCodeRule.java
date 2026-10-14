package com.acme.finance.spendctl.receipt.receiptquota;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record CappedReceiptQuotaAllowedCodeRule(List<String> allowed) implements CappedReceiptQuotaRule {
    @Override
    public List<String> check(CappedReceiptQuota item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is too long", item.getCode())));
        }
        return new ArrayList<>();
    }
}
