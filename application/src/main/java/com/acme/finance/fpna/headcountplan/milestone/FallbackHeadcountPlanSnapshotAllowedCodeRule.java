package com.acme.finance.fpna.headcountplan.milestone;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record FallbackHeadcountPlanSnapshotAllowedCodeRule(
        List<String> allowed) implements FallbackHeadcountPlanSnapshotRule {
    @Override
    public List<String> check(FallbackHeadcountPlanSnapshot item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is missing", item.getCode())));
        }
        return new ArrayList<>();
    }
}
