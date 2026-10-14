package com.acme.finance.taxops.withholding.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record WithholdingCheckpointRequiredChannelRule(String message) implements WithholdingCheckpointRule {
    @Override
    public List<String> check(WithholdingCheckpoint item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
