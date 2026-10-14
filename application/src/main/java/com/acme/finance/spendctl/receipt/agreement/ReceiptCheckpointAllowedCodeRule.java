package com.acme.finance.spendctl.receipt.agreement;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ReceiptCheckpointAllowedCodeRule(List<String> allowed) implements ReceiptCheckpointRule {
    @Override
    public List<String> check(ReceiptCheckpoint item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is below minimum", item.getCode())));
        }
        return new ArrayList<>();
    }
}
