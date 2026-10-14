package com.acme.finance.spendctl.receipt.receiptallocation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ReceiptExceptionAllowedCodeRule(List<String> allowed) implements ReceiptExceptionRule {
    @Override
    public List<String> check(ReceiptException item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is out of range", item.getCode())));
        }
        return new ArrayList<>();
    }
}
