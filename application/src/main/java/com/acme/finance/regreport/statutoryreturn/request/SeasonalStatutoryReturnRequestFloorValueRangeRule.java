package com.acme.finance.regreport.statutoryreturn.request;

import java.util.ArrayList;
import java.util.List;

public record SeasonalStatutoryReturnRequestFloorValueRangeRule(
        double min,
        double max) implements SeasonalStatutoryReturnRequestRule {
    @Override
    public List<String> check(SeasonalStatutoryReturnRequest item) {
        double value = item.getFloorValue();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("floor value %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
