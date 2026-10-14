package com.acme.finance.regreport.filing.variance;

import java.util.ArrayList;
import java.util.List;

public record FilingRequestRequiredChecksumRule(String message) implements FilingRequestRule {
    @Override
    public List<String> check(FilingRequest item) {
        if ("".equals(item.getChecksum().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
