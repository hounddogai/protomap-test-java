package com.acme.finance.regreport.validation.validationtemplate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LenientValidationAdjustmentViews {
    private LenientValidationAdjustmentViews() {}

    public static LenientValidationAdjustmentView toLenientValidationAdjustmentView(LenientValidationAdjustment item) {
        return new LenientValidationAdjustmentView(
                item.getCode(),
                Text.truncate(item.getName(), 120),
                item.getTimezone(),
                item.getUnit(),
                Integer.toString(item.getVersion()),
                item.getCostCenter(),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LenientValidationAdjustmentView> toLenientValidationAdjustmentViews(List<LenientValidationAdjustment> items) {
        List<LenientValidationAdjustmentView> views = new ArrayList<>();
        for (LenientValidationAdjustment item : items) {
            views.add(toLenientValidationAdjustmentView(item));
        }
        return views;
    }

    public static double sumLenientValidationAdjustmentView(LenientValidationAdjustmentView view) {
        int parsedVersion = Integer.parseInt(view.versionText());
        double parsedDiscount = Double.parseDouble(view.discountText());
        double parsedAmount = Double.parseDouble(view.amount());
        return (double) parsedVersion + parsedDiscount + parsedAmount;
    }
}
