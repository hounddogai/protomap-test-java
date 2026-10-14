package com.acme.finance.investor.fund.recorditem;

import java.util.ArrayList;
import java.util.List;

public record FundThresholdChecksumLengthRule(int maxLength) implements FundThresholdRule {
    @Override
    public List<String> check(FundThreshold item) {
        int size = item.getChecksum().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("checksum is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
