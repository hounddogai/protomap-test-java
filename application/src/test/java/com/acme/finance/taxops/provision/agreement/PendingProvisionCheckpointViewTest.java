package com.acme.finance.taxops.provision.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PendingProvisionCheckpointViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PendingProvisionCheckpoint item = PendingProvisionCheckpoints.newPendingProvisionCheckpoint("code-275", "title-397");
        PendingProvisionCheckpointView view = PendingProvisionCheckpointViews.toPendingProvisionCheckpointView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PendingProvisionCheckpointViews.toPendingProvisionCheckpointViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
