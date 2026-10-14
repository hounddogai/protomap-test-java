package com.acme.finance.investor.fund.preference;

import java.util.ArrayList;
import java.util.List;

public record ManualFundMappingArchivedGuardRule(double limit) implements ManualFundMappingRule {
    @Override
    public List<String> check(ManualFundMapping item) {
        if (item.isArchived() && item.getScore() > limit) {
            return new ArrayList<>(List.of(
                    String.format("score %s exceeds %s while archived", item.getScore(), limit)));
        }
        return new ArrayList<>();
    }
}
