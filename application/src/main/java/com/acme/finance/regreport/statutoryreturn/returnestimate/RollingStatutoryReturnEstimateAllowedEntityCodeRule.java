package com.acme.finance.regreport.statutoryreturn.returnestimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RollingStatutoryReturnEstimateAllowedEntityCodeRule(
        List<String> allowed) implements RollingStatutoryReturnEstimateRule {
    @Override
    public List<String> check(RollingStatutoryReturnEstimate item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getEntityCode()))) {
            return new ArrayList<>(List.of(String.format("entity code %s is not allowed", item.getEntityCode())));
        }
        return new ArrayList<>();
    }
}
