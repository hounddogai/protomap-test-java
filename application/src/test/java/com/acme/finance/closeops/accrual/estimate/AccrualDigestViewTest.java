package com.acme.finance.closeops.accrual.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class AccrualDigestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        AccrualDigest item = AccrualDigests.newAccrualDigest("code-334", "name-806");
        AccrualDigestView view = AccrualDigestViews.toAccrualDigestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, AccrualDigestViews.toAccrualDigestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
