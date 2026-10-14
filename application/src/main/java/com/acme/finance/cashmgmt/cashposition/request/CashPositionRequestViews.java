package com.acme.finance.cashmgmt.cashposition.request;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CashPositionRequestViews {
    private CashPositionRequestViews() {}

    public static CashPositionRequestView toCashPositionRequestView(CashPositionRequest item) {
        return new CashPositionRequestView(
                Text.truncate(item.getCode(), 80),
                item.getTitle(),
                Text.truncate(item.getChecksum(), 120),
                Text.truncate(item.getContactEmail(), 120),
                Integer.toString(item.getBatchSize()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CashPositionRequestView> toCashPositionRequestViews(List<CashPositionRequest> items) {
        List<CashPositionRequestView> views = new ArrayList<>();
        for (CashPositionRequest item : items) {
            views.add(toCashPositionRequestView(item));
        }
        return views;
    }

    public static double sumCashPositionRequestView(CashPositionRequestView view) {
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        return (double) parsedBatchSize;
    }
}
