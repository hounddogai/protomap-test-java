package com.acme.finance.spendctl.receipt.bundle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ReceiptMetricAllowedCodeRule(List<String> allowed) implements ReceiptMetricRule {
    @Override
    public List<String> check(ReceiptMetric item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is duplicated", item.getCode())));
        }
        return new ArrayList<>();
    }
}
