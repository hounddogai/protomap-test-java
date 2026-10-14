package com.acme.finance.cashmgmt.pool.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PoolSnapshotViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PoolSnapshot item = PoolSnapshots.newPoolSnapshot("code-401", "name-701");
        PoolSnapshotView view = PoolSnapshotViews.toPoolSnapshotView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PoolSnapshotViews.toPoolSnapshotViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
