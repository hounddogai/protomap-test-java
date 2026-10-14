package com.acme.finance.spendctl.policybreach.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class MemoryRollingPolicyBreachMetricStoreTest {
    @Test
    void findsWhatItSaved() {
        RollingPolicyBreachMetricStore store = RollingPolicyBreachMetricStores.newMemoryRollingPolicyBreachMetricStore();
        RollingPolicyBreachMetric item = RollingPolicyBreachMetrics.newRollingPolicyBreachMetric("code-298", "title-798");
        store.save(item);
        RollingPolicyBreachMetric found = store.find(item.getCode()).orElse(null);
        if (found == null) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(item.getCode(), found.getCode(), "code");
        assertEquals(1, store.list().size(), "count");
    }
}
