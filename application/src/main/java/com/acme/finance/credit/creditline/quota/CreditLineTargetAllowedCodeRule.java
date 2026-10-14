package com.acme.finance.credit.creditline.quota;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record CreditLineTargetAllowedCodeRule(List<String> allowed) implements CreditLineTargetRule {
    @Override
    public List<String> check(CreditLineTarget item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is unknown", item.getCode())));
        }
        return new ArrayList<>();
    }
}
