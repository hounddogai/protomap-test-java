package com.acme.finance.regreport.statutoryreturn.request;

import java.util.ArrayList;
import java.util.List;

public record SeasonalStatutoryReturnRequestActiveGuardRule(
        double limit) implements SeasonalStatutoryReturnRequestRule {
    @Override
    public List<String> check(SeasonalStatutoryReturnRequest item) {
        if (item.isActive() && item.getFloorValue() > limit) {
            return new ArrayList<>(List.of(
                    String.format("floor value %s exceeds %s while active", item.getFloorValue(), limit)));
        }
        return new ArrayList<>();
    }
}
