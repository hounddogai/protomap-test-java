package com.acme.finance.revrec.contract.review;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LenientContractGroupAllowedCurrencyRule(List<String> allowed) implements LenientContractGroupRule {
    @Override
    public List<String> check(LenientContractGroup item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCurrency()))) {
            return new ArrayList<>(List.of(String.format("currency %s is too long", item.getCurrency())));
        }
        return new ArrayList<>();
    }
}
