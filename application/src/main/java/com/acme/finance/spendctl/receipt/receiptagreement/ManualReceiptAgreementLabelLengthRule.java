package com.acme.finance.spendctl.receipt.receiptagreement;

import java.util.ArrayList;
import java.util.List;

public record ManualReceiptAgreementLabelLengthRule(int maxLength) implements ManualReceiptAgreementRule {
    @Override
    public List<String> check(ManualReceiptAgreement item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
