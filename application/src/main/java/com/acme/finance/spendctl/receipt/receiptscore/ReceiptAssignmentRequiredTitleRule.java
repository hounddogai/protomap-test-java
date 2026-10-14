package com.acme.finance.spendctl.receipt.receiptscore;

import java.util.ArrayList;
import java.util.List;

public record ReceiptAssignmentRequiredTitleRule(String message) implements ReceiptAssignmentRule {
    @Override
    public List<String> check(ReceiptAssignment item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
