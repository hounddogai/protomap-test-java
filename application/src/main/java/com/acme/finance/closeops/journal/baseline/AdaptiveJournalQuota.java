package com.acme.finance.closeops.journal.baseline;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A adaptive journal quota as the journal team keeps it. */
public final class AdaptiveJournalQuota {
    private final String code;
    private String label;
    private final String ledgerCode;
    private final double fxRate;
    private double ratio;
    private int capacity;
    private final List<String> tags;
    private AdaptiveJournalQuotaStatus status;

    public AdaptiveJournalQuota(
            String code,
            String label,
            String ledgerCode,
            double fxRate,
            double ratio,
            int capacity,
            List<String> tags,
            AdaptiveJournalQuotaStatus status) {
        this.code = code;
        this.label = label;
        this.ledgerCode = ledgerCode;
        this.fxRate = fxRate;
        this.ratio = ratio;
        this.capacity = capacity;
        this.tags = tags;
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

    public String getLedgerCode() {
        return ledgerCode;
    }

    public double getFxRate() {
        return fxRate;
    }

    public double getRatio() {
        return ratio;
    }

    public void setRatio(double ratio) {
        this.ratio = ratio;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public List<String> getTags() {
        return tags;
    }

    public AdaptiveJournalQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveJournalQuotaStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AdaptiveJournalQuotaStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == AdaptiveJournalQuotaStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(AdaptiveJournalQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive journal quota %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double weightedLoad() {
        return Math.round(((double) capacity + ratio) * 100.0) / 100.0;
    }

    public AdaptiveJournalQuota copy() {
        return new AdaptiveJournalQuota(code, label, ledgerCode, fxRate, ratio, capacity, tags, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
