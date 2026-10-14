package com.acme.finance.fpna.driver.metric;

import java.util.ArrayList;
import java.util.List;

public record DriverRecordRequiredContactEmailRule(String message) implements DriverRecordRule {
    @Override
    public List<String> check(DriverRecord item) {
        if ("".equals(item.getContactEmail().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
