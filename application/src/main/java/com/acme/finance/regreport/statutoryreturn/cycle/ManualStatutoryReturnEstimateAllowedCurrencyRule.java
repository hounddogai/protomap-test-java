package com.acme.finance.regreport.statutoryreturn.cycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ManualStatutoryReturnEstimateAllowedCurrencyRule(
        List<String> allowed) implements ManualStatutoryReturnEstimateRule {
    @Override
    public List<String> check(ManualStatutoryReturnEstimate item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCurrency()))) {
            return new ArrayList<>(List.of(String.format("currency %s is duplicated", item.getCurrency())));
        }
        return new ArrayList<>();
    }
}
