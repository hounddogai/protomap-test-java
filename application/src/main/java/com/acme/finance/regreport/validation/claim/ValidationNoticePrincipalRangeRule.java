package com.acme.finance.regreport.validation.claim;

import java.util.ArrayList;
import java.util.List;

public record ValidationNoticePrincipalRangeRule(double min, double max) implements ValidationNoticeRule {
    @Override
    public List<String> check(ValidationNotice item) {
        double value = item.getPrincipal();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("principal %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
