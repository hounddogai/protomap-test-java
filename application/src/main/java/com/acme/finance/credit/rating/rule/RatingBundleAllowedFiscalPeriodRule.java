package com.acme.finance.credit.rating.rule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RatingBundleAllowedFiscalPeriodRule(List<String> allowed) implements RatingBundleRule {
    @Override
    public List<String> check(RatingBundle item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getFiscalPeriod()))) {
            return new ArrayList<>(List.of(String.format("fiscal period %s is below minimum", item.getFiscalPeriod())));
        }
        return new ArrayList<>();
    }
}
