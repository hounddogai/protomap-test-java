package com.acme.finance.fpna.driver.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record DriverNoticeRequiredLabelRule(String message) implements DriverNoticeRule {
    @Override
    public List<String> check(DriverNotice item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
