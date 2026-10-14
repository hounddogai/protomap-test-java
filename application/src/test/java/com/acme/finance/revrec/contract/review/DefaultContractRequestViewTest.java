package com.acme.finance.revrec.contract.review;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class DefaultContractRequestViewTest {
    @Test
    void showsTheStatusInCapitals() {
        DefaultContractRequest item = DefaultContractRequests.newDefaultContractRequest("code-659", "label-680");
        DefaultContractRequestView view = DefaultContractRequestViews.toDefaultContractRequestView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, DefaultContractRequestViews.toDefaultContractRequestViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
