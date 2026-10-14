package com.acme.finance.taxops.withholding.rule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record BatchedWithholdingManifestAllowedCodeRule(
        List<String> allowed) implements BatchedWithholdingManifestRule {
    @Override
    public List<String> check(BatchedWithholdingManifest item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is too long", item.getCode())));
        }
        return new ArrayList<>();
    }
}
