package com.acme.finance.regreport.filing.reservation;

import java.util.ArrayList;
import java.util.List;

public record FilingMappingRequiredChannelRule(String message) implements FilingMappingRule {
    @Override
    public List<String> check(FilingMapping item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
