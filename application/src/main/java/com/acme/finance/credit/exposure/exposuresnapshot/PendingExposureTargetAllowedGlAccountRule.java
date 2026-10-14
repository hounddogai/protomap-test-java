package com.acme.finance.credit.exposure.exposuresnapshot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PendingExposureTargetAllowedGlAccountRule(List<String> allowed) implements PendingExposureTargetRule {
    @Override
    public List<String> check(PendingExposureTarget item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getGlAccount()))) {
            return new ArrayList<>(List.of(String.format("gl account %s is expired", item.getGlAccount())));
        }
        return new ArrayList<>();
    }
}
