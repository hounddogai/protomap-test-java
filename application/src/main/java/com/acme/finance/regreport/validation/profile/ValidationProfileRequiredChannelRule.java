package com.acme.finance.regreport.validation.profile;

import java.util.ArrayList;
import java.util.List;

public record ValidationProfileRequiredChannelRule(String message) implements ValidationProfileRule {
    @Override
    public List<String> check(ValidationProfile item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
