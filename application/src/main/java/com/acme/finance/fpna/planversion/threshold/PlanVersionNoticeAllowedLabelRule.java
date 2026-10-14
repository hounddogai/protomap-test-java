package com.acme.finance.fpna.planversion.threshold;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PlanVersionNoticeAllowedLabelRule(List<String> allowed) implements PlanVersionNoticeRule {
    @Override
    public List<String> check(PlanVersionNotice item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is not allowed", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
