package com.acme.finance.fpna.planversion.adjustment;

import java.util.ArrayList;
import java.util.List;

public record PlanVersionAgreementLedgerCodeLengthRule(int maxLength) implements PlanVersionAgreementRule {
    @Override
    public List<String> check(PlanVersionAgreement item) {
        int size = item.getLedgerCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("ledger code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
