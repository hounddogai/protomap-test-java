package com.acme.finance.credit.creditline.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record BatchedCreditLineRollupRequiredInvoiceRefRule(String message) implements BatchedCreditLineRollupRule {
    @Override
    public List<String> check(BatchedCreditLineRollup item) {
        if ("".equals(item.getInvoiceRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
