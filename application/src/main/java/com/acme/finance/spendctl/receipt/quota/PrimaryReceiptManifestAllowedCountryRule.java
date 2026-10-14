package com.acme.finance.spendctl.receipt.quota;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PrimaryReceiptManifestAllowedCountryRule(List<String> allowed) implements PrimaryReceiptManifestRule {
    @Override
    public List<String> check(PrimaryReceiptManifest item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCountry()))) {
            return new ArrayList<>(List.of(String.format("country %s is inconsistent", item.getCountry())));
        }
        return new ArrayList<>();
    }
}
