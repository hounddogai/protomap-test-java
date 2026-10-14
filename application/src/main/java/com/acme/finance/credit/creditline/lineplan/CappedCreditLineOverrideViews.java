package com.acme.finance.credit.creditline.lineplan;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedCreditLineOverrideViews {
    private CappedCreditLineOverrideViews() {}

    public static CappedCreditLineOverrideView toCappedCreditLineOverrideView(CappedCreditLineOverride item) {
        return new CappedCreditLineOverrideView(
                Text.truncate(item.getCode(), 80),
                item.getLabel(),
                item.getFiscalPeriod(),
                Integer.toString(item.getRetries()),
                Text.truncate(item.getPhone(), 40),
                item.getUnit(),
                String.valueOf(item.isApproved()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CappedCreditLineOverrideView> toCappedCreditLineOverrideViews(List<CappedCreditLineOverride> items) {
        List<CappedCreditLineOverrideView> views = new ArrayList<>();
        for (CappedCreditLineOverride item : items) {
            views.add(toCappedCreditLineOverrideView(item));
        }
        return views;
    }

    public static double sumCappedCreditLineOverrideView(CappedCreditLineOverrideView view) {
        int parsedRetries = Integer.parseInt(view.retries());
        return (double) parsedRetries;
    }
}
