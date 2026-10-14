package com.acme.finance.spendctl.receipt.batch;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LenientReceiptVarianceAllowedCodeRule(List<String> allowed) implements LenientReceiptVarianceRule {
    @Override
    public List<String> check(LenientReceiptVariance item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is unknown", item.getCode())));
        }
        return new ArrayList<>();
    }
}
