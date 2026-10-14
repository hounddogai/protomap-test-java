package com.acme.finance.leasing.lease.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LeaseTargetViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LeaseTarget item = LeaseTargets.newLeaseTarget("code-606", "label-932");
        LeaseTargetView view = LeaseTargetViews.toLeaseTargetView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LeaseTargetViews.toLeaseTargetViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
