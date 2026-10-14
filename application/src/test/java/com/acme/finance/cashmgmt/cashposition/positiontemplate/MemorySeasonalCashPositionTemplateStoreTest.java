package com.acme.finance.cashmgmt.cashposition.positiontemplate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemorySeasonalCashPositionTemplateStoreTest {
    @Test
    void findsWhatItSaved() {
        SeasonalCashPositionTemplateStore store = SeasonalCashPositionTemplateStores.newMemorySeasonalCashPositionTemplateStore();
        SeasonalCashPositionTemplate item = SeasonalCashPositionTemplates.newSeasonalCashPositionTemplate("code-157", "label-160");
        store.save(item);
        SeasonalCashPositionTemplate found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
