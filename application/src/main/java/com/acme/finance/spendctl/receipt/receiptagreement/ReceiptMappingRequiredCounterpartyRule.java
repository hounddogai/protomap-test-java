package com.acme.finance.spendctl.receipt.receiptagreement;

import java.util.ArrayList;
import java.util.List;

public record ReceiptMappingRequiredCounterpartyRule(String message) implements ReceiptMappingRule {
    @Override
    public List<String> check(ReceiptMapping item) {
        if ("".equals(item.getCounterparty().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
