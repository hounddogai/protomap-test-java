package com.acme.finance.fpna.allocation.window;

import java.util.ArrayList;
import java.util.List;

public record CappedAllocationDraftCodeLengthRule(int maxLength) implements CappedAllocationDraftRule {
    @Override
    public List<String> check(CappedAllocationDraft item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
