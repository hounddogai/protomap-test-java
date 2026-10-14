package com.acme.finance.revrec.contract.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class LenientContractVarianceViewTest {
    @Test
    void showsTheStatusInCapitals() {
        LenientContractVariance item = LenientContractVariances.newLenientContractVariance("code-557", "title-185");
        LenientContractVarianceView view = LenientContractVarianceViews.toLenientContractVarianceView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, LenientContractVarianceViews.toLenientContractVarianceViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
