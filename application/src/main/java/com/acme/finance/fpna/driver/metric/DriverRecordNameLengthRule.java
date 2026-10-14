package com.acme.finance.fpna.driver.metric;

import java.util.ArrayList;
import java.util.List;

public record DriverRecordNameLengthRule(int maxLength) implements DriverRecordRule {
    @Override
    public List<String> check(DriverRecord item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
