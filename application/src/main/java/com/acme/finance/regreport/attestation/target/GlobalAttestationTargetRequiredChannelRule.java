package com.acme.finance.regreport.attestation.target;

import java.util.ArrayList;
import java.util.List;

public record GlobalAttestationTargetRequiredChannelRule(String message) implements GlobalAttestationTargetRule {
    @Override
    public List<String> check(GlobalAttestationTarget item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
