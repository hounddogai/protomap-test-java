package com.acme.finance.taxops.provision.group;

import java.util.ArrayList;
import java.util.List;

public record ProvisionEntryPinnedGuardRule(double limit) implements ProvisionEntryRule {
    @Override
    public List<String> check(ProvisionEntry item) {
        if (item.isPinned() && item.getDiscount() > limit) {
            return new ArrayList<>(List.of(
                    String.format("discount %s exceeds %s while pinned", item.getDiscount(), limit)));
        }
        return new ArrayList<>();
    }
}
