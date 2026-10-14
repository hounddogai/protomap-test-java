package com.acme.finance.taxops.withholding.proposal;

import java.util.ArrayList;
import java.util.List;

public record WithholdingBatchInvoiceRefLengthRule(int maxLength) implements WithholdingBatchRule {
    @Override
    public List<String> check(WithholdingBatch item) {
        int size = item.getInvoiceRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("invoice ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
