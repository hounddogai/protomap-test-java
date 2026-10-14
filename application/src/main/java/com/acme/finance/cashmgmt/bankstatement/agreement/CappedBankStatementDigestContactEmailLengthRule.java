package com.acme.finance.cashmgmt.bankstatement.agreement;

import java.util.ArrayList;
import java.util.List;

public record CappedBankStatementDigestContactEmailLengthRule(int maxLength) implements CappedBankStatementDigestRule {
    @Override
    public List<String> check(CappedBankStatementDigest item) {
        int size = item.getContactEmail().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("contact email is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
