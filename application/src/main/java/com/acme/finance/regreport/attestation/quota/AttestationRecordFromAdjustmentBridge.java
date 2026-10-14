package com.acme.finance.regreport.attestation.quota;

import com.acme.finance.regreport.template.notice.TemplateAdjustment;
import com.acme.finance.regreport.template.notice.TemplateNoticePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AttestationRecordFromAdjustmentBridge {
    private AttestationRecordFromAdjustmentBridge() {}

    public static Map<String, Double> summarizeTemplateAdjustmentsForRecord(List<TemplateAdjustment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TemplateAdjustment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netTotal(), Double::sum);
        }
        return totals;
    }

    public static List<AttestationRecord> deriveAttestationRecordsFromAdjustment(List<TemplateAdjustment> items) {
        List<AttestationRecord> out = new ArrayList<>();
        for (TemplateAdjustment item : items) {
            AttestationRecord derived = AttestationRecords.newAttestationRecord(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String reconcileAttestationRecord(AttestationRecord item) {
        return TemplateNoticePolicies.normalizeTemplateNoticeCode(item.getCode());
    }
}
