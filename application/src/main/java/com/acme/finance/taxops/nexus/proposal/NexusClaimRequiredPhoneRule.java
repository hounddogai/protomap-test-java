package com.acme.finance.taxops.nexus.proposal;

import java.util.ArrayList;
import java.util.List;

public record NexusClaimRequiredPhoneRule(String message) implements NexusClaimRule {
    @Override
    public List<String> check(NexusClaim item) {
        if ("".equals(item.getPhone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
