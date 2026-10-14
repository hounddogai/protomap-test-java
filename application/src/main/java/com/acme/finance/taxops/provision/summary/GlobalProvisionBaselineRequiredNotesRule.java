package com.acme.finance.taxops.provision.summary;

import java.util.ArrayList;
import java.util.List;

public record GlobalProvisionBaselineRequiredNotesRule(String message) implements GlobalProvisionBaselineRule {
    @Override
    public List<String> check(GlobalProvisionBaseline item) {
        if ("".equals(item.getNotes().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
