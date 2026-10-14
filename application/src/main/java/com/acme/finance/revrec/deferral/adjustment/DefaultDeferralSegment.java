package com.acme.finance.revrec.deferral.adjustment;

import com.acme.finance.kit.text.Text;

/** The record of a default deferral segment and its current status. */
public final class DefaultDeferralSegment {
    private final String code;
    private final String title;
    private int quantity;
    private int retries;
    private String ledgerCode;
    private final String segment;
    private final String category;
    private int revision;
    private final double ceiling;
    private DefaultDeferralSegmentStatus status;

    public DefaultDeferralSegment(
            String code,
            String title,
            int quantity,
            int retries,
            String ledgerCode,
            String segment,
            String category,
            int revision,
            double ceiling,
            DefaultDeferralSegmentStatus status) {
        this.code = code;
        this.title = title;
        this.quantity = quantity;
        this.retries = retries;
        this.ledgerCode = ledgerCode;
        this.segment = segment;
        this.category = category;
        this.revision = revision;
        this.ceiling = ceiling;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public int getRetries() {
        return retries;
    }

    public void setRetries(int retries) {
        this.retries = retries;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public String getSegment() {
        return segment;
    }

    public String getCategory() {
        return category;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getCeiling() {
        return ceiling;
    }

    public DefaultDeferralSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultDeferralSegmentStatus status) {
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

    public boolean canMoveTo(DefaultDeferralSegmentStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == DefaultDeferralSegmentStatus.SCHEDULED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == DefaultDeferralSegmentStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(DefaultDeferralSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default deferral segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double weightedValue() {
        return Math.round((double) quantity * ceiling * 100.0) / 100.0;
    }

    public DefaultDeferralSegment copy() {
        return new DefaultDeferralSegment(
                code,
                title,
                quantity,
                retries,
                ledgerCode,
                segment,
                category,
                revision,
                ceiling,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
