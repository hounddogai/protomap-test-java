package com.acme.finance.fpna.driver.summary;

import java.util.ArrayList;
import java.util.List;

public record PrimaryDriverScheduleEntityCodeLengthRule(int maxLength) implements PrimaryDriverScheduleRule {
    @Override
    public List<String> check(PrimaryDriverSchedule item) {
        int size = item.getEntityCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("entity code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
