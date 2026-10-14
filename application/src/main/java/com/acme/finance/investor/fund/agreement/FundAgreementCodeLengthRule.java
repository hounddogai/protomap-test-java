package com.acme.finance.investor.fund.agreement;

import java.util.ArrayList;
import java.util.List;

public record FundAgreementCodeLengthRule(int maxLength) implements FundAgreementRule {
    @Override
    public List<String> check(FundAgreement item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
