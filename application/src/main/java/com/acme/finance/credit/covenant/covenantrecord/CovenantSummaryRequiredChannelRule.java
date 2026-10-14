package com.acme.finance.credit.covenant.covenantrecord;

import java.util.ArrayList;
import java.util.List;

public record CovenantSummaryRequiredChannelRule(String message) implements CovenantSummaryRule {
    @Override
    public List<String> check(CovenantSummary item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
