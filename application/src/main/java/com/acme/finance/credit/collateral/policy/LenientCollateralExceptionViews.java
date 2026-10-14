package com.acme.finance.credit.collateral.policy;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LenientCollateralExceptionViews {
    private LenientCollateralExceptionViews() {}

    public static LenientCollateralExceptionView toLenientCollateralExceptionView(LenientCollateralException item) {
        return new LenientCollateralExceptionView(
                Text.truncate(item.getCode(), 120),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Integer.toString(item.getExpiresAt()),
                item.getSource(),
                Integer.toString(item.getSequence()),
                item.getSummary(),
                Integer.toString(item.getLimit()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                item.getGlAccount(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LenientCollateralExceptionView> toLenientCollateralExceptionViews(List<LenientCollateralException> items) {
        List<LenientCollateralExceptionView> views = new ArrayList<>();
        for (LenientCollateralException item : items) {
            views.add(toLenientCollateralExceptionView(item));
        }
        return views;
    }

    public static double sumLenientCollateralExceptionView(LenientCollateralExceptionView view) {
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        int parsedSequence = Integer.parseInt(view.sequenceText());
        return parsedInterestRate + (double) parsedExpiresAt + (double) parsedSequence;
    }
}
