package com.acme.finance.taxops.taxlot.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryLenientTaxLotAuditStoreTest {
    @Test
    void findsWhatItSaved() {
        LenientTaxLotAuditStore store = LenientTaxLotAuditStores.newMemoryLenientTaxLotAuditStore();
        LenientTaxLotAudit item = LenientTaxLotAudits.newLenientTaxLotAudit("code-777", "name-59");
        store.save(item);
        LenientTaxLotAudit found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
