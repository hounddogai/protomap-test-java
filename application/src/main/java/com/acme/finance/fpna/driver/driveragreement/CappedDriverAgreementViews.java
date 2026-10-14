package com.acme.finance.fpna.driver.driveragreement;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedDriverAgreementViews {
    private CappedDriverAgreementViews() {}

    public static CappedDriverAgreementView toCappedDriverAgreementView(CappedDriverAgreement item) {
        return new CappedDriverAgreementView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                Text.truncate(item.getSummary(), 40),
                Integer.toString(item.getUpdatedAt()),
                Text.truncate(item.getExternalRef(), 40),
                item.getCurrency(),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                Integer.toString(item.getTenorDays()),
                item.getSegment(),
                item.getCostCenter(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CappedDriverAgreementView> toCappedDriverAgreementViews(List<CappedDriverAgreement> items) {
        List<CappedDriverAgreementView> views = new ArrayList<>();
        for (CappedDriverAgreement item : items) {
            views.add(toCappedDriverAgreementView(item));
        }
        return views;
    }

    public static double sumCappedDriverAgreementView(CappedDriverAgreementView view) {
        double parsedMinimum = Double.parseDouble(view.minimum());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        double parsedAmount = Double.parseDouble(view.amountText());
        return parsedMinimum + (double) parsedUpdatedAt + parsedAmount;
    }
}
