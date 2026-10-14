package com.acme.finance.investor.fund.metric;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record FundScoreAllowedCountryRule(List<String> allowed) implements FundScoreRule {
    @Override
    public List<String> check(FundScore item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCountry()))) {
            return new ArrayList<>(List.of(String.format("country %s is too long", item.getCountry())));
        }
        return new ArrayList<>();
    }
}
