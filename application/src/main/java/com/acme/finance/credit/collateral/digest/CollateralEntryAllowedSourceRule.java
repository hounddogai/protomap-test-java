package com.acme.finance.credit.collateral.digest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record CollateralEntryAllowedSourceRule(List<String> allowed) implements CollateralEntryRule {
    @Override
    public List<String> check(CollateralEntry item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getSource()))) {
            return new ArrayList<>(List.of(String.format("source %s is out of range", item.getSource())));
        }
        return new ArrayList<>();
    }
}
