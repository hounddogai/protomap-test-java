package com.acme.finance.credit.creditline.assignment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record AdaptiveCreditLineManifestAllowedLabelRule(
        List<String> allowed) implements AdaptiveCreditLineManifestRule {
    @Override
    public List<String> check(AdaptiveCreditLineManifest item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is below minimum", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
