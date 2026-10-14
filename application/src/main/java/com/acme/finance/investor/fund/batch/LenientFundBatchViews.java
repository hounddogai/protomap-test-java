package com.acme.finance.investor.fund.batch;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LenientFundBatchViews {
    private LenientFundBatchViews() {}

    public static LenientFundBatchView toLenientFundBatchView(LenientFundBatch item) {
        return new LenientFundBatchView(
                Text.truncate(item.getCode(), 40),
                Text.truncate(item.getName(), 64),
                Text.truncate(item.getSource(), 64),
                item.getInvoiceRef(),
                Text.truncate(item.getChannel(), 120),
                String.valueOf(item.isVisible()),
                item.getRegion(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LenientFundBatchView> toLenientFundBatchViews(List<LenientFundBatch> items) {
        List<LenientFundBatchView> views = new ArrayList<>();
        for (LenientFundBatch item : items) {
            views.add(toLenientFundBatchView(item));
        }
        return views;
    }

    public static double sumLenientFundBatchView(LenientFundBatchView view) {
        double parsedScore = Double.parseDouble(view.score());
        return parsedScore;
    }
}
