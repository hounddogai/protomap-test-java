package com.acme.finance.credit.creditline.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record BatchedCreditLineRollupInvoiceRefLengthRule(int maxLength) implements BatchedCreditLineRollupRule {
    @Override
    public List<String> check(BatchedCreditLineRollup item) {
        int size = item.getInvoiceRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("invoice ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
