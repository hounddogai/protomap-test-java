package com.acme.finance.closeops.accrual.accrualassignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ManualAccrualDigestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ManualAccrualDigest item = ManualAccrualDigests.newManualAccrualDigest("code-981", "name-683");
        ManualAccrualDigestView view = ManualAccrualDigestViews.toManualAccrualDigestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ManualAccrualDigestViews.toManualAccrualDigestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
