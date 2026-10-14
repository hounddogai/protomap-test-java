package com.acme.finance.investor.commitment.proposal;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record DefaultCommitmentForecastAllowedOwnerIdRule(
        List<String> allowed) implements DefaultCommitmentForecastRule {
    @Override
    public List<String> check(DefaultCommitmentForecast item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getOwnerId()))) {
            return new ArrayList<>(List.of(String.format("owner id %s is duplicated", item.getOwnerId())));
        }
        return new ArrayList<>();
    }
}
