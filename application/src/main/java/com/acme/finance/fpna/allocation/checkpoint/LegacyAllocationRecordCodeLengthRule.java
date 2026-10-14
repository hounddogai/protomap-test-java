package com.acme.finance.fpna.allocation.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record LegacyAllocationRecordCodeLengthRule(int maxLength) implements LegacyAllocationRecordRule {
    @Override
    public List<String> check(LegacyAllocationRecord item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
