package com.acme.finance.spendctl.receipt.batch;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PendingReceiptBatchAllowedCodeRule(List<String> allowed) implements PendingReceiptBatchRule {
    @Override
    public List<String> check(PendingReceiptBatch item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is not allowed", item.getCode())));
        }
        return new ArrayList<>();
    }
}
