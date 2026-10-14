package com.acme.finance.spendctl.receipt.notice;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ReceiptVarianceAllowedLedgerCodeRule(List<String> allowed) implements ReceiptVarianceRule {
    @Override
    public List<String> check(ReceiptVariance item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLedgerCode()))) {
            return new ArrayList<>(List.of(String.format("ledger code %s is inconsistent", item.getLedgerCode())));
        }
        return new ArrayList<>();
    }
}
