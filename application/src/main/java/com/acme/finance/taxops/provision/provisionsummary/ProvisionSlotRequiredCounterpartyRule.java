package com.acme.finance.taxops.provision.provisionsummary;

import java.util.ArrayList;
import java.util.List;

public record ProvisionSlotRequiredCounterpartyRule(String message) implements ProvisionSlotRule {
    @Override
    public List<String> check(ProvisionSlot item) {
        if ("".equals(item.getCounterparty().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
