package com.acme.finance.taxops.taxlot.audit;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LenientTaxLotAuditViews {
    private LenientTaxLotAuditViews() {}

    public static LenientTaxLotAuditView toLenientTaxLotAuditView(LenientTaxLotAudit item) {
        return new LenientTaxLotAuditView(
                Text.truncate(item.getCode(), 64),
                item.getName(),
                item.getTitle(),
                Integer.toString(item.getStartsAt()),
                item.getEntityCode(),
                item.getSegment(),
                Text.truncate(item.getRegion(), 80),
                Text.truncate(item.getSummary(), 80),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LenientTaxLotAuditView> toLenientTaxLotAuditViews(List<LenientTaxLotAudit> items) {
        List<LenientTaxLotAuditView> views = new ArrayList<>();
        for (LenientTaxLotAudit item : items) {
            views.add(toLenientTaxLotAuditView(item));
        }
        return views;
    }

    public static double sumLenientTaxLotAuditView(LenientTaxLotAuditView view) {
        int parsedStartsAt = Integer.parseInt(view.startsAtText());
        return (double) parsedStartsAt;
    }
}
