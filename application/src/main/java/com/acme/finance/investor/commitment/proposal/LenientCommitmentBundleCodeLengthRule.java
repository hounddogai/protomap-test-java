package com.acme.finance.investor.commitment.proposal;

import java.util.ArrayList;
import java.util.List;

public record LenientCommitmentBundleCodeLengthRule(int maxLength) implements LenientCommitmentBundleRule {
    @Override
    public List<String> check(LenientCommitmentBundle item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
