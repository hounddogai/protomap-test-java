package com.acme.finance.fpna.driver.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record DriverNoticeValueDateRangeRule(int min, int max) implements DriverNoticeRule {
    @Override
    public List<String> check(DriverNotice item) {
        int value = item.getValueDate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("value date %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("value date %s is above %s", value, max));
        }
        return problems;
    }
}
