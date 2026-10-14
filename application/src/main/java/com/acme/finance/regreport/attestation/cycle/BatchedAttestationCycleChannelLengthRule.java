package com.acme.finance.regreport.attestation.cycle;

import java.util.ArrayList;
import java.util.List;

public record BatchedAttestationCycleChannelLengthRule(int maxLength) implements BatchedAttestationCycleRule {
    @Override
    public List<String> check(BatchedAttestationCycle item) {
        int size = item.getChannel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("channel is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
