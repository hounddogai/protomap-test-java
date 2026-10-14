package com.acme.finance.investor.commitment.forecast;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record CommitmentForecastAllowedCodeRule(List<String> allowed) implements CommitmentForecastRule {
    @Override
    public List<String> check(CommitmentForecast item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is inconsistent", item.getCode())));
        }
        return new ArrayList<>();
    }
}
