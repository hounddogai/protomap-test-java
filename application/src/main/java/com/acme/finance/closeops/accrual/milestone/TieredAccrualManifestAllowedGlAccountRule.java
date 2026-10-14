package com.acme.finance.closeops.accrual.milestone;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record TieredAccrualManifestAllowedGlAccountRule(List<String> allowed) implements TieredAccrualManifestRule {
    @Override
    public List<String> check(TieredAccrualManifest item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getGlAccount()))) {
            return new ArrayList<>(List.of(String.format("gl account %s is inconsistent", item.getGlAccount())));
        }
        return new ArrayList<>();
    }
}
