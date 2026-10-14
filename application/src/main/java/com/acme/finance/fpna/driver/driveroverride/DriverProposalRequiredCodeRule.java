package com.acme.finance.fpna.driver.driveroverride;

import java.util.ArrayList;
import java.util.List;

public record DriverProposalRequiredCodeRule(String message) implements DriverProposalRule {
    @Override
    public List<String> check(DriverProposal item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
