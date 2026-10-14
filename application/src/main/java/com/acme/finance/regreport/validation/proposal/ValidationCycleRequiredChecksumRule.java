package com.acme.finance.regreport.validation.proposal;

import java.util.ArrayList;
import java.util.List;

public record ValidationCycleRequiredChecksumRule(String message) implements ValidationCycleRule {
    @Override
    public List<String> check(ValidationCycle item) {
        if ("".equals(item.getChecksum().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
