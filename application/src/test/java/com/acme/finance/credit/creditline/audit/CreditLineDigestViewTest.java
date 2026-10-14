package com.acme.finance.credit.creditline.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class CreditLineDigestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        CreditLineDigest item = CreditLineDigests.newCreditLineDigest("code-458", "name-433");
        CreditLineDigestView view = CreditLineDigestViews.toCreditLineDigestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, CreditLineDigestViews.toCreditLineDigestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
