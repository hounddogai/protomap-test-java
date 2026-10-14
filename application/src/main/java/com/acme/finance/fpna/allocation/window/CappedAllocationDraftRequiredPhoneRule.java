package com.acme.finance.fpna.allocation.window;

import java.util.ArrayList;
import java.util.List;

public record CappedAllocationDraftRequiredPhoneRule(String message) implements CappedAllocationDraftRule {
    @Override
    public List<String> check(CappedAllocationDraft item) {
        if ("".equals(item.getPhone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
