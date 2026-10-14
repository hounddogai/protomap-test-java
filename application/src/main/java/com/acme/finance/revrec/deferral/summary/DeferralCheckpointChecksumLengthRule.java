package com.acme.finance.revrec.deferral.summary;

import java.util.ArrayList;
import java.util.List;

public record DeferralCheckpointChecksumLengthRule(int maxLength) implements DeferralCheckpointRule {
    @Override
    public List<String> check(DeferralCheckpoint item) {
        int size = item.getChecksum().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("checksum is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
