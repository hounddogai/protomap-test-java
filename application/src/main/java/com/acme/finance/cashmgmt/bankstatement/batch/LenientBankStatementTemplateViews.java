package com.acme.finance.cashmgmt.bankstatement.batch;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LenientBankStatementTemplateViews {
    private LenientBankStatementTemplateViews() {}

    public static LenientBankStatementTemplateView toLenientBankStatementTemplateView(LenientBankStatementTemplate item) {
        return new LenientBankStatementTemplateView(
                item.getCode(),
                item.getTitle(),
                Text.truncate(item.getCostCenter(), 80),
                Text.truncate(item.getCategory(), 80),
                Text.truncate(item.getSegment(), 80),
                Integer.toString(item.getRevision()),
                Integer.toString(item.getCapacity()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LenientBankStatementTemplateView> toLenientBankStatementTemplateViews(List<LenientBankStatementTemplate> items) {
        List<LenientBankStatementTemplateView> views = new ArrayList<>();
        for (LenientBankStatementTemplate item : items) {
            views.add(toLenientBankStatementTemplateView(item));
        }
        return views;
    }

    public static double sumLenientBankStatementTemplateView(LenientBankStatementTemplateView view) {
        int parsedRevision = Integer.parseInt(view.revision());
        int parsedCapacity = Integer.parseInt(view.capacityText());
        double parsedTaxRate = Double.parseDouble(view.taxRateText());
        return (double) parsedRevision + (double) parsedCapacity + parsedTaxRate;
    }
}
