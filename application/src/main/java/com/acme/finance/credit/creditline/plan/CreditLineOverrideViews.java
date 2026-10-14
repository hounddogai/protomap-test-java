package com.acme.finance.credit.creditline.plan;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CreditLineOverrideViews {
    private CreditLineOverrideViews() {}

    public static CreditLineOverrideView toCreditLineOverrideView(CreditLineOverride item) {
        return new CreditLineOverrideView(
                item.getCode(),
                item.getLabel(),
                Text.truncate(item.getEntityCode(), 80),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                item.getPhone(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CreditLineOverrideView> toCreditLineOverrideViews(List<CreditLineOverride> items) {
        List<CreditLineOverrideView> views = new ArrayList<>();
        for (CreditLineOverride item : items) {
            views.add(toCreditLineOverrideView(item));
        }
        return views;
    }

    public static double sumCreditLineOverrideView(CreditLineOverrideView view) {
        double parsedRatio = Double.parseDouble(view.ratio());
        return parsedRatio;
    }
}
