package com.acme.finance.credit.creditline.slot;

import java.util.ArrayList;
import java.util.List;

public record PendingCreditLineAgreementRequiredSourceRule(String message) implements PendingCreditLineAgreementRule {
    @Override
    public List<String> check(PendingCreditLineAgreement item) {
        if ("".equals(item.getSource().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
