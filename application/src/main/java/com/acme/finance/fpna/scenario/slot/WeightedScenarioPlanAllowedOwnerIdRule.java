package com.acme.finance.fpna.scenario.slot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record WeightedScenarioPlanAllowedOwnerIdRule(List<String> allowed) implements WeightedScenarioPlanRule {
    @Override
    public List<String> check(WeightedScenarioPlan item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getOwnerId()))) {
            return new ArrayList<>(List.of(String.format("owner id %s is expired", item.getOwnerId())));
        }
        return new ArrayList<>();
    }
}
