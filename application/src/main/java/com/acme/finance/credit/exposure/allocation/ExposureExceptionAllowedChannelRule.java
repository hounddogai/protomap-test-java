package com.acme.finance.credit.exposure.allocation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ExposureExceptionAllowedChannelRule(List<String> allowed) implements ExposureExceptionRule {
    @Override
    public List<String> check(ExposureException item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getChannel()))) {
            return new ArrayList<>(List.of(String.format("channel %s is inconsistent", item.getChannel())));
        }
        return new ArrayList<>();
    }
}
