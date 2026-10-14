package com.acme.finance.regreport.statutoryreturn.threshold;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnThresholdAllowedEntityCodeRule(
        List<String> allowed) implements StatutoryReturnThresholdRule {
    @Override
    public List<String> check(StatutoryReturnThreshold item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getEntityCode()))) {
            return new ArrayList<>(List.of(String.format("entity code %s is below minimum", item.getEntityCode())));
        }
        return new ArrayList<>();
    }
}
