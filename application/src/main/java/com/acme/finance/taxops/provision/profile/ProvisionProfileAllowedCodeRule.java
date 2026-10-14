package com.acme.finance.taxops.provision.profile;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ProvisionProfileAllowedCodeRule(List<String> allowed) implements ProvisionProfileRule {
    @Override
    public List<String> check(ProvisionProfile item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is blocked", item.getCode())));
        }
        return new ArrayList<>();
    }
}
