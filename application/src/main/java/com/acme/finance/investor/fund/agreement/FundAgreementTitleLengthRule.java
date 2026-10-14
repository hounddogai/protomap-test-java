package com.acme.finance.investor.fund.agreement;

import java.util.ArrayList;
import java.util.List;

public record FundAgreementTitleLengthRule(int maxLength) implements FundAgreementRule {
    @Override
    public List<String> check(FundAgreement item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
