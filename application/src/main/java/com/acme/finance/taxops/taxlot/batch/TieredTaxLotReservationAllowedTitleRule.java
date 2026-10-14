package com.acme.finance.taxops.taxlot.batch;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record TieredTaxLotReservationAllowedTitleRule(List<String> allowed) implements TieredTaxLotReservationRule {
    @Override
    public List<String> check(TieredTaxLotReservation item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is too long", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
