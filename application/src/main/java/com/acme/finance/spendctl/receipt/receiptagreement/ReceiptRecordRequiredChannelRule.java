package com.acme.finance.spendctl.receipt.receiptagreement;

import java.util.ArrayList;
import java.util.List;

public record ReceiptRecordRequiredChannelRule(String message) implements ReceiptRecordRule {
    @Override
    public List<String> check(ReceiptRecord item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
