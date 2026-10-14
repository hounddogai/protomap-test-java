package com.acme.finance.cashmgmt.pool.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PoolDigestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PoolDigest item = PoolDigests.newPoolDigest("code-445", "name-460");
        PoolDigestView view = PoolDigestViews.toPoolDigestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PoolDigestViews.toPoolDigestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
