package com.acme.finance.fpna.driver.driveroverride;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record DriverProposalCodePrefixRule(String prefix) implements DriverProposalRule {
    @Override
    public List<String> check(DriverProposal item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
