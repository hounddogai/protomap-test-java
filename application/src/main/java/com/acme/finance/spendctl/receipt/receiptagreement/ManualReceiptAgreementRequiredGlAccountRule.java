package com.acme.finance.spendctl.receipt.receiptagreement;

import java.util.ArrayList;
import java.util.List;

public record ManualReceiptAgreementRequiredGlAccountRule(String message) implements ManualReceiptAgreementRule {
    @Override
    public List<String> check(ManualReceiptAgreement item) {
        if ("".equals(item.getGlAccount().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
