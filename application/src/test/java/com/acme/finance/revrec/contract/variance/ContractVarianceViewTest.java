package com.acme.finance.revrec.contract.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class ContractVarianceViewTest {
    @Test
    void showsTheStatusInCapitals() {
        ContractVariance item = ContractVariances.newContractVariance("code-229", "label-858");
        ContractVarianceView view = ContractVarianceViews.toContractVarianceView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, ContractVarianceViews.toContractVarianceViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
