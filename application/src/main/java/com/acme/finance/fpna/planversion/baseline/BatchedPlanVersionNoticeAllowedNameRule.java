package com.acme.finance.fpna.planversion.baseline;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record BatchedPlanVersionNoticeAllowedNameRule(List<String> allowed) implements BatchedPlanVersionNoticeRule {
    @Override
    public List<String> check(BatchedPlanVersionNotice item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is duplicated", item.getName())));
        }
        return new ArrayList<>();
    }
}
