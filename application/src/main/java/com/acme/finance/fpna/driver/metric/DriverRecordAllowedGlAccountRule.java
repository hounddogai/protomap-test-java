package com.acme.finance.fpna.driver.metric;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record DriverRecordAllowedGlAccountRule(List<String> allowed) implements DriverRecordRule {
    @Override
    public List<String> check(DriverRecord item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getGlAccount()))) {
            return new ArrayList<>(List.of(String.format("gl account %s is unknown", item.getGlAccount())));
        }
        return new ArrayList<>();
    }
}
