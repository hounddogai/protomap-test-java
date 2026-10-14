package com.acme.finance.cashmgmt.bankstatement.batch;

import java.util.ArrayList;
import java.util.List;

public record LenientBankStatementProfileGlAccountLengthRule(int maxLength) implements LenientBankStatementProfileRule {
    @Override
    public List<String> check(LenientBankStatementProfile item) {
        int size = item.getGlAccount().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("gl account is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
