package com.acme.finance.revrec.standaloneprice.digest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record StandalonePriceSnapshotAllowedOwnerIdRule(List<String> allowed) implements StandalonePriceSnapshotRule {
    @Override
    public List<String> check(StandalonePriceSnapshot item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getOwnerId()))) {
            return new ArrayList<>(List.of(String.format("owner id %s is out of range", item.getOwnerId())));
        }
        return new ArrayList<>();
    }
}
