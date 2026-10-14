package com.acme.finance.credit.collateral.batch;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record CappedCollateralRollupAllowedTimezoneRule(List<String> allowed) implements CappedCollateralRollupRule {
    @Override
    public List<String> check(CappedCollateralRollup item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTimezone()))) {
            return new ArrayList<>(List.of(String.format("timezone %s is above maximum", item.getTimezone())));
        }
        return new ArrayList<>();
    }
}
