package com.acme.finance.investor.commitment.digest;

import java.util.ArrayList;
import java.util.List;

public record CommitmentDigestCodeLengthRule(int maxLength) implements CommitmentDigestRule {
    @Override
    public List<String> check(CommitmentDigest item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
