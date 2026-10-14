package com.acme.finance.cashmgmt.liquidity.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLiquidityAgreementStoreTest {
    @Test
    void findsWhatItSaved() {
        LiquidityAgreementStore store = LiquidityAgreementStores.newMemoryLiquidityAgreementStore();
        LiquidityAgreement item = LiquidityAgreements.newLiquidityAgreement("code-75", "label-563");
        store.save(item);
        LiquidityAgreement found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
