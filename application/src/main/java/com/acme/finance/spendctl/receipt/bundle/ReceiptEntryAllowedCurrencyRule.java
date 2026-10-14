package com.acme.finance.spendctl.receipt.bundle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ReceiptEntryAllowedCurrencyRule(List<String> allowed) implements ReceiptEntryRule {
    @Override
    public List<String> check(ReceiptEntry item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCurrency()))) {
            return new ArrayList<>(List.of(String.format("currency %s is above maximum", item.getCurrency())));
        }
        return new ArrayList<>();
    }
}
