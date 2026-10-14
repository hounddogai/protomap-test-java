package com.acme.finance.fpna.variance.notice;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PrimaryVarianceNoticeAllowedGlAccountRule(List<String> allowed) implements PrimaryVarianceNoticeRule {
    @Override
    public List<String> check(PrimaryVarianceNotice item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getGlAccount()))) {
            return new ArrayList<>(List.of(String.format("gl account %s is unknown", item.getGlAccount())));
        }
        return new ArrayList<>();
    }
}
