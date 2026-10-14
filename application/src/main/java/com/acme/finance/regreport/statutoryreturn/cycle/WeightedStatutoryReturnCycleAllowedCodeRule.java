package com.acme.finance.regreport.statutoryreturn.cycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record WeightedStatutoryReturnCycleAllowedCodeRule(
        List<String> allowed) implements WeightedStatutoryReturnCycleRule {
    @Override
    public List<String> check(WeightedStatutoryReturnCycle item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is not allowed", item.getCode())));
        }
        return new ArrayList<>();
    }
}
