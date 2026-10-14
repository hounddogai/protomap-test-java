package com.acme.finance.credit.exposure.budget;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record TieredExposureBundleAllowedChannelRule(List<String> allowed) implements TieredExposureBundleRule {
    @Override
    public List<String> check(TieredExposureBundle item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getChannel()))) {
            return new ArrayList<>(List.of(String.format("channel %s is inconsistent", item.getChannel())));
        }
        return new ArrayList<>();
    }
}
