package com.acme.finance.leasing.remeasurement.rollup;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RemeasurementNoticeAllowedNameRule(List<String> allowed) implements RemeasurementNoticeRule {
    @Override
    public List<String> check(RemeasurementNotice item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is not allowed", item.getName())));
        }
        return new ArrayList<>();
    }
}
