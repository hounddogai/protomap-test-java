package com.acme.finance.taxops.provision.group;

import java.util.ArrayList;
import java.util.List;

public record ProvisionGroupActiveGuardRule(double limit) implements ProvisionGroupRule {
    @Override
    public List<String> check(ProvisionGroup item) {
        if (item.isActive() && item.getWeight() > limit) {
            return new ArrayList<>(List.of(
                    String.format("weight %s exceeds %s while active", item.getWeight(), limit)));
        }
        return new ArrayList<>();
    }
}
