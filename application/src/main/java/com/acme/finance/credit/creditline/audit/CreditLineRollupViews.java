package com.acme.finance.credit.creditline.audit;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CreditLineRollupViews {
    private CreditLineRollupViews() {}

    public static CreditLineRollupView toCreditLineRollupView(CreditLineRollup item) {
        return new CreditLineRollupView(
                item.getCode(),
                item.getName(),
                Text.truncate(item.getNotes(), 64),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                Integer.toString(item.getQuantity()),
                item.getChannel(),
                Integer.toString(item.getUpdatedAt()),
                Integer.toString(item.getValueDate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CreditLineRollupView> toCreditLineRollupViews(List<CreditLineRollup> items) {
        List<CreditLineRollupView> views = new ArrayList<>();
        for (CreditLineRollup item : items) {
            views.add(toCreditLineRollupView(item));
        }
        return views;
    }

    public static double sumCreditLineRollupView(CreditLineRollupView view) {
        double parsedThreshold = Double.parseDouble(view.threshold());
        int parsedQuantity = Integer.parseInt(view.quantityText());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        return parsedThreshold + (double) parsedQuantity + (double) parsedUpdatedAt;
    }
}
