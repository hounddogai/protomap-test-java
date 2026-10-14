package com.acme.finance.fpna.driver.tier;

import java.util.ArrayList;
import java.util.List;

public record WeightedDriverTierChecksumLengthRule(int maxLength) implements WeightedDriverTierRule {
    @Override
    public List<String> check(WeightedDriverTier item) {
        int size = item.getChecksum().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("checksum is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
