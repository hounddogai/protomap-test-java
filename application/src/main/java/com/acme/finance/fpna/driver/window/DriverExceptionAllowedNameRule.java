package com.acme.finance.fpna.driver.window;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record DriverExceptionAllowedNameRule(List<String> allowed) implements DriverExceptionRule {
    @Override
    public List<String> check(DriverException item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is expired", item.getName())));
        }
        return new ArrayList<>();
    }
}
