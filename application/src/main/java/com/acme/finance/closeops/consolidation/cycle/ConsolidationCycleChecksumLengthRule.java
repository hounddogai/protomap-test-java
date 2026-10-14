package com.acme.finance.closeops.consolidation.cycle;

import java.util.ArrayList;
import java.util.List;

public record ConsolidationCycleChecksumLengthRule(int maxLength) implements ConsolidationCycleRule {
    @Override
    public List<String> check(ConsolidationCycle item) {
        int size = item.getChecksum().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("checksum is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
