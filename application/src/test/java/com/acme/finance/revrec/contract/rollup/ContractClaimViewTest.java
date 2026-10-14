package com.acme.finance.revrec.contract.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ContractClaimViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ContractClaim item = ContractClaims.newContractClaim("code-244", "title-974");
        ContractClaimView view = ContractClaimViews.toContractClaimView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ContractClaimViews.toContractClaimViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
