package com.acme.finance.leasing.renewal.renewalpolicy;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RenewalBundleAllowedCodeRule(List<String> allowed) implements RenewalBundleRule {
    @Override
    public List<String> check(RenewalBundle item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is expired", item.getCode())));
        }
        return new ArrayList<>();
    }
}
