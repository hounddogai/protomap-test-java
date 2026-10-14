package com.acme.finance.closeops.accrual.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LenientAccrualDigestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LenientAccrualDigest item = LenientAccrualDigests.newLenientAccrualDigest("code-45", "name-325");
        LenientAccrualDigestView view = LenientAccrualDigestViews.toLenientAccrualDigestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LenientAccrualDigestViews.toLenientAccrualDigestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
