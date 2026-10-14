package com.acme.finance.fpna.driver.driveroverride;

import java.util.ArrayList;
import java.util.List;

public record DriverProposalNotesLengthRule(int maxLength) implements DriverProposalRule {
    @Override
    public List<String> check(DriverProposal item) {
        int size = item.getNotes().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("notes is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
