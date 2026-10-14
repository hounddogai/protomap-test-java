package com.acme.finance.revrec.deferral.request;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record DeferralBundleAllowedCodeRule(List<String> allowed) implements DeferralBundleRule {
    @Override
    public List<String> check(DeferralBundle item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is duplicated", item.getCode())));
        }
        return new ArrayList<>();
    }
}
