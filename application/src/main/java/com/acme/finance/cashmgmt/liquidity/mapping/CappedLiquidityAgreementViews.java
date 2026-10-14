package com.acme.finance.cashmgmt.liquidity.mapping;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedLiquidityAgreementViews {
    private CappedLiquidityAgreementViews() {}

    public static CappedLiquidityAgreementView toCappedLiquidityAgreementView(CappedLiquidityAgreement item) {
        return new CappedLiquidityAgreementView(
                Text.truncate(item.getCode(), 80),
                item.getName(),
                item.getReviewer(),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Integer.toString(item.getAttempts()),
                item.getGlAccount(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CappedLiquidityAgreementView> toCappedLiquidityAgreementViews(List<CappedLiquidityAgreement> items) {
        List<CappedLiquidityAgreementView> views = new ArrayList<>();
        for (CappedLiquidityAgreement item : items) {
            views.add(toCappedLiquidityAgreementView(item));
        }
        return views;
    }

    public static double sumCappedLiquidityAgreementView(CappedLiquidityAgreementView view) {
        double parsedMaximum = Double.parseDouble(view.maximumText());
        double parsedBudget = Double.parseDouble(view.budget());
        int parsedAttempts = Integer.parseInt(view.attemptsText());
        return parsedMaximum + parsedBudget + (double) parsedAttempts;
    }
}
