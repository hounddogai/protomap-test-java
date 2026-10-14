package com.acme.finance.taxops.taxlot.group;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryTaxLotAuditStoreTest {
    @Test
    void findsWhatItSaved() {
        TaxLotAuditStore store = TaxLotAuditStores.newMemoryTaxLotAuditStore();
        TaxLotAudit item = TaxLotAudits.newTaxLotAudit("code-367", "name-557");
        store.save(item);
        TaxLotAudit found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
