package com.acme.finance.regreport.statutoryreturn.notice;

import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnNoticeRateRangeRule(double min, double max) implements StatutoryReturnNoticeRule {
    @Override
    public List<String> check(StatutoryReturnNotice item) {
        double value = item.getRate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("rate %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("rate %s is above %s", value, max));
        }
        return problems;
    }
}
