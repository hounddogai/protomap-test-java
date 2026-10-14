package com.acme.finance.investor.commitment.proposal;

import java.util.ArrayList;
import java.util.List;

public record CommitmentAgreementCodeLengthRule(int maxLength) implements CommitmentAgreementRule {
    @Override
    public List<String> check(CommitmentAgreement item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
