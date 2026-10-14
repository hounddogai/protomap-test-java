package com.acme.finance.fpna.driver.driveroverride;

import java.util.ArrayList;
import java.util.List;

public record DriverScheduleLabelLengthRule(int maxLength) implements DriverScheduleRule {
    @Override
    public List<String> check(DriverSchedule item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
