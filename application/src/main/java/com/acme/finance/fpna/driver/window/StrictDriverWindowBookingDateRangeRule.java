package com.acme.finance.fpna.driver.window;

import java.util.ArrayList;
import java.util.List;

public record StrictDriverWindowBookingDateRangeRule(int min, int max) implements StrictDriverWindowRule {
    @Override
    public List<String> check(StrictDriverWindow item) {
        int value = item.getBookingDate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("booking date %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("booking date %s is above %s", value, max));
        }
        return problems;
    }
}
