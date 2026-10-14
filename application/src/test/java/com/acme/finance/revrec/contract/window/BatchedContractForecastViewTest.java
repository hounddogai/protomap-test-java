package com.acme.finance.revrec.contract.window;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.junit.jupiter.api.Test;

class BatchedContractForecastViewTest {
    @Test
    void showsTheStatusInCapitals() {
        BatchedContractForecast item = BatchedContractForecasts.newBatchedContractForecast("code-389", "name-740");
        BatchedContractForecastView view = BatchedContractForecastViews.toBatchedContractForecastView(item);
        assertEquals(String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT), view.statusLabel(), "status label");
        assertEquals(2, BatchedContractForecastViews.toBatchedContractForecastViews(new ArrayList<>(List.of(item, item))).size(), "views");
    }
}
