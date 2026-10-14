package com.acme.finance.credit.exposure.defaultexposurebundle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ExposureCheckpointAllowedCodeRule(List<String> allowed) implements ExposureCheckpointRule {
    @Override
    public List<String> check(ExposureCheckpoint item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is out of range", item.getCode())));
        }
        return new ArrayList<>();
    }
}
