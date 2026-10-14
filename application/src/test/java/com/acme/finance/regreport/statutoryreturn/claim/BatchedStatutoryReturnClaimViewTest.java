package com.acme.finance.regreport.statutoryreturn.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BatchedStatutoryReturnClaimViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BatchedStatutoryReturnClaim item = BatchedStatutoryReturnClaims.newBatchedStatutoryReturnClaim("code-26", "label-564");
        BatchedStatutoryReturnClaimView view = BatchedStatutoryReturnClaimViews.toBatchedStatutoryReturnClaimView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BatchedStatutoryReturnClaimViews.toBatchedStatutoryReturnClaimViews(
                new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
