package com.acme.finance.taxops.filing.cycle;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a filing score and its current status. */
public final class FilingScore {
    private final String code;
    private final String label;
    private String entityCode;
    private String notes;
    private final int attempts;
    private final String reviewer;
    private final double exposure;
    private int quantity;
    private final List<String> tags;
    private final String invoiceRef;
    private final double ceiling;
    private FilingScoreStatus status;

    public FilingScore(
            String code,
            String label,
            String entityCode,
            String notes,
            int attempts,
            String reviewer,
            double exposure,
            int quantity,
            List<String> tags,
            String invoiceRef,
            double ceiling,
            FilingScoreStatus status) {
        this.code = code;
        this.label = label;
        this.entityCode = entityCode;
        this.notes = notes;
        this.attempts = attempts;
        this.reviewer = reviewer;
        this.exposure = exposure;
        this.quantity = quantity;
        this.tags = tags;
        this.invoiceRef = invoiceRef;
        this.ceiling = ceiling;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getReviewer() {
        return reviewer;
    }

    public double getExposure() {
        return exposure;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public double getCeiling() {
        return ceiling;
    }

    public FilingScoreStatus getStatus() {
        return status;
    }

    public void setStatus(FilingScoreStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(FilingScoreStatus next) {
        switch (status) {
            case OPEN -> {
                return next == FilingScoreStatus.RESOLVED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == FilingScoreStatus.REOPENED || next == FilingScoreStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == FilingScoreStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(FilingScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("filing score %s cannot move from %s to %s", code, status, next));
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

    public double projectedVolume() {
        return Math.round((exposure - (double) attempts) * 100.0) / 100.0;
    }

    public FilingScore copy() {
        return new FilingScore(
                code,
                label,
                entityCode,
                notes,
                attempts,
                reviewer,
                exposure,
                quantity,
                tags,
                invoiceRef,
                ceiling,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
