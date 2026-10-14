package com.acme.finance.revrec.deferral.assignment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record DeferralDigestAllowedExternalRefRule(List<String> allowed) implements DeferralDigestRule {
    @Override
    public List<String> check(DeferralDigest item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getExternalRef()))) {
            return new ArrayList<>(List.of(String.format("external ref %s is duplicated", item.getExternalRef())));
        }
        return new ArrayList<>();
    }
}
