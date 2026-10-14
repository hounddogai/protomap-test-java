package com.acme.finance.cashmgmt.bankstatement.statementclaim;

import java.util.ArrayList;
import java.util.List;

public record StrictBankStatementClaimInvoiceRefLengthRule(int maxLength) implements StrictBankStatementClaimRule {
    @Override
    public List<String> check(StrictBankStatementClaim item) {
        int size = item.getInvoiceRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("invoice ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
