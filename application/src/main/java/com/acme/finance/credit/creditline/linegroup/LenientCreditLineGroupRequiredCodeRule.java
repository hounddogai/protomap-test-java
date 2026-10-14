package com.acme.finance.credit.creditline.linegroup;

import java.util.ArrayList;
import java.util.List;

public record LenientCreditLineGroupRequiredCodeRule(String message) implements LenientCreditLineGroupRule {
    @Override
    public List<String> check(LenientCreditLineGroup item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
