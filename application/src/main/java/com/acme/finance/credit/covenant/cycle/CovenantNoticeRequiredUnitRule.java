package com.acme.finance.credit.covenant.cycle;

import java.util.ArrayList;
import java.util.List;

public record CovenantNoticeRequiredUnitRule(String message) implements CovenantNoticeRule {
    @Override
    public List<String> check(CovenantNotice item) {
        if ("".equals(item.getUnit().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
