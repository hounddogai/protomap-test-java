package com.acme.finance.spendctl.receipt.request;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveReceiptRequestChecksumLengthRule(int maxLength) implements AdaptiveReceiptRequestRule {
    @Override
    public List<String> check(AdaptiveReceiptRequest item) {
        int size = item.getChecksum().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("checksum is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
