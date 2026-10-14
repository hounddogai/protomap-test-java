package com.acme.finance.investor.fund.batch;

import java.util.ArrayList;
import java.util.List;

public record LenientFundBatchInvoiceRefLengthRule(int maxLength) implements LenientFundBatchRule {
    @Override
    public List<String> check(LenientFundBatch item) {
        int size = item.getInvoiceRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("invoice ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
