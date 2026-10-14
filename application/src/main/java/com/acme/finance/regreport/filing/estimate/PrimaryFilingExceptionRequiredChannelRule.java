package com.acme.finance.regreport.filing.estimate;

import java.util.ArrayList;
import java.util.List;

public record PrimaryFilingExceptionRequiredChannelRule(String message) implements PrimaryFilingExceptionRule {
    @Override
    public List<String> check(PrimaryFilingException item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
