package com.acme.finance.revrec.contract.review;

import java.util.ArrayList;
import java.util.List;

public record LenientContractGroupPinnedGuardRule(int limit) implements LenientContractGroupRule {
    @Override
    public List<String> check(LenientContractGroup item) {
        if (item.isPinned() && item.getAttempts() > limit) {
            return new ArrayList<>(List.of(
                    String.format("attempts %s exceeds %s while pinned", item.getAttempts(), limit)));
        }
        return new ArrayList<>();
    }
}
