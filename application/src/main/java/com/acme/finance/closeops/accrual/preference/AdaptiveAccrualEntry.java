package com.acme.finance.closeops.accrual.preference;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A adaptive accrual entry. Its code is unique within a tenant. */
public final class AdaptiveAccrualEntry {
    private final String code;
    private final String label;
    private final String description;
    private final String ledgerCode;
    private final int tenorDays;
    private final double interestRate;
    private final String glAccount;
    private final double minimum;
    private final int priority;
    private final List<String> tags;
    private final String summary;
    private AdaptiveAccrualEntryStatus status;

    public AdaptiveAccrualEntry(
            String code,
            String label,
            String description,
            String ledgerCode,
            int tenorDays,
            double interestRate,
            String glAccount,
            double minimum,
            int priority,
            List<String> tags,
            String summary,
            AdaptiveAccrualEntryStatus status) {
        this.code = code;
        this.label = label;
        this.description = description;
        this.ledgerCode = ledgerCode;
        this.tenorDays = tenorDays;
        this.interestRate = interestRate;
        this.glAccount = glAccount;
        this.minimum = minimum;
        this.priority = priority;
        this.tags = tags;
        this.summary = summary;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getDescription() {
        return description;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public double getMinimum() {
        return minimum;
    }

    public int getPriority() {
        return priority;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getSummary() {
        return summary;
    }

    public AdaptiveAccrualEntryStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveAccrualEntryStatus status) {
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

    public boolean canMoveTo(AdaptiveAccrualEntryStatus next) {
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
                return next == AdaptiveAccrualEntryStatus.COMPLETED || next == AdaptiveAccrualEntryStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == AdaptiveAccrualEntryStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(AdaptiveAccrualEntryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive accrual entry %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "adaptive accrual entry", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double netTotal() {
        return Math.round(((double) priority + (double) tenorDays) * 100.0) / 100.0;
    }

    public AdaptiveAccrualEntry copy() {
        return new AdaptiveAccrualEntry(
                code,
                label,
                description,
                ledgerCode,
                tenorDays,
                interestRate,
                glAccount,
                minimum,
                priority,
                tags,
                summary,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
