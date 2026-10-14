package com.acme.finance.credit.exposure.allocation;

import java.util.ArrayList;
import java.util.List;

public record ExposureExceptionRequiredChannelRule(String message) implements ExposureExceptionRule {
    @Override
    public List<String> check(ExposureException item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
