package com.acme.finance.revrec.deferral.baseline;

import java.util.ArrayList;
import java.util.List;

public record CappedDeferralCheckpointTitleLengthRule(int maxLength) implements CappedDeferralCheckpointRule {
    @Override
    public List<String> check(CappedDeferralCheckpoint item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
