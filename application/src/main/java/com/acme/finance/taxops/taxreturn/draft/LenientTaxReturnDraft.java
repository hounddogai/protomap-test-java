package com.acme.finance.taxops.taxreturn.draft;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A lenient tax return draft as the tax return team keeps it. */
public final class LenientTaxReturnDraft {
    private final String code;
    private String label;
    private final String costCenter;
    private final String ledgerCode;
    private final double amount;
    private final List<String> tags;
    private final String currency;
    private final int limit;
    private double taxRate;
    private int endsAt;
    private LenientTaxReturnDraftStatus status;

    public LenientTaxReturnDraft(
            String code,
            String label,
            String costCenter,
            String ledgerCode,
            double amount,
            List<String> tags,
            String currency,
            int limit,
            double taxRate,
            int endsAt,
            LenientTaxReturnDraftStatus status) {
        this.code = code;
        this.label = label;
        this.costCenter = costCenter;
        this.ledgerCode = ledgerCode;
        this.amount = amount;
        this.tags = tags;
        this.currency = currency;
        this.limit = limit;
        this.taxRate = taxRate;
        this.endsAt = endsAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public double getAmount() {
        return amount;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getCurrency() {
        return currency;
    }

    public int getLimit() {
        return limit;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public LenientTaxReturnDraftStatus getStatus() {
        return status;
    }

    public void setStatus(LenientTaxReturnDraftStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LenientTaxReturnDraftStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case IN_PROGRESS, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == LenientTaxReturnDraftStatus.COMPLETED;
            }
            case COMPLETED -> {
                return next == LenientTaxReturnDraftStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(LenientTaxReturnDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient tax return draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double weightedVolume() {
        return Math.round(((double) limit - amount) * 100.0) / 100.0;
    }

    public LenientTaxReturnDraft copy() {
        return new LenientTaxReturnDraft(
                code,
                label,
                costCenter,
                ledgerCode,
                amount,
                tags,
                currency,
                limit,
                taxRate,
                endsAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
