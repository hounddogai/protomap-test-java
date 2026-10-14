package com.acme.finance.credit.creditline.segment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ScheduledCreditLineManifestAllowedLabelRule(
        List<String> allowed) implements ScheduledCreditLineManifestRule {
    @Override
    public List<String> check(ScheduledCreditLineManifest item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is expired", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
