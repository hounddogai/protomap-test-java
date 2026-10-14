package com.acme.finance.closeops.periodclose.digest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PeriodCloseDigestAllowedCodeRule(List<String> allowed) implements PeriodCloseDigestRule {
    @Override
    public List<String> check(PeriodCloseDigest item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is expired", item.getCode())));
        }
        return new ArrayList<>();
    }
}
