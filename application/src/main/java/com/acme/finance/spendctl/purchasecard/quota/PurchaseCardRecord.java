package com.acme.finance.spendctl.purchasecard.quota;

import com.acme.finance.kit.text.Text;

/** A purchase card record. Its code is unique within a tenant. */
public final class PurchaseCardRecord {
    private final String code;
    private final String label;
    private final double maximum;
    private final boolean archived;
    private final double threshold;
    private PurchaseCardRecordStatus status;

    public PurchaseCardRecord(
            String code,
            String label,
            double maximum,
            boolean archived,
            double threshold,
            PurchaseCardRecordStatus status) {
        this.code = code;
        this.label = label;
        this.maximum = maximum;
        this.archived = archived;
        this.threshold = threshold;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getMaximum() {
        return maximum;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getThreshold() {
        return threshold;
    }

    public PurchaseCardRecordStatus getStatus() {
        return status;
    }

    public void setStatus(PurchaseCardRecordStatus status) {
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

    public boolean canMoveTo(PurchaseCardRecordStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PurchaseCardRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("purchase card record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double effectiveLoad() {
        return Math.round((maximum - threshold) * 100.0) / 100.0;
    }

    public PurchaseCardRecord copy() {
        return new PurchaseCardRecord(code, label, maximum, archived, threshold, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
