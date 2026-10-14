package com.acme.finance.regreport.attestation.target;

import java.util.ArrayList;
import java.util.List;

public record GlobalAttestationTargetChannelLengthRule(int maxLength) implements GlobalAttestationTargetRule {
    @Override
    public List<String> check(GlobalAttestationTarget item) {
        int size = item.getChannel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("channel is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
