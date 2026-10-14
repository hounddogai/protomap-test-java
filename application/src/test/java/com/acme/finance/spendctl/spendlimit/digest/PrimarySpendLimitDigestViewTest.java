package com.acme.finance.spendctl.spendlimit.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class PrimarySpendLimitDigestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        PrimarySpendLimitDigest item = PrimarySpendLimitDigests.newPrimarySpendLimitDigest("code-116", "name-972");
        PrimarySpendLimitDigestView view = PrimarySpendLimitDigestViews.toPrimarySpendLimitDigestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, PrimarySpendLimitDigestViews.toPrimarySpendLimitDigestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
