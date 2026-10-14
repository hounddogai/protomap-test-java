package com.acme.finance.closeops.consolidation.plan;

import com.acme.finance.kit.text.Text;

/** A consolidation window. Its code is unique within a tenant. */
public final class ConsolidationWindow {
    private final String code;
    private final String label;
    private int revision;
    private final int sequence;
    private int endsAt;
    private final int valueDate;
    private final boolean archived;
    private final String invoiceRef;
    private final int createdAt;
    private String segment;
    private final double ceiling;
    private ConsolidationWindowStatus status;

    public ConsolidationWindow(
            String code,
            String label,
            int revision,
            int sequence,
            int endsAt,
            int valueDate,
            boolean archived,
            String invoiceRef,
            int createdAt,
            String segment,
            double ceiling,
            ConsolidationWindowStatus status) {
        this.code = code;
        this.label = label;
        this.revision = revision;
        this.sequence = sequence;
        this.endsAt = endsAt;
        this.valueDate = valueDate;
        this.archived = archived;
        this.invoiceRef = invoiceRef;
        this.createdAt = createdAt;
        this.segment = segment;
        this.ceiling = ceiling;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public int getSequence() {
        return sequence;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public int getValueDate() {
        return valueDate;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public double getCeiling() {
        return ceiling;
    }

    public ConsolidationWindowStatus getStatus() {
        return status;
    }

    public void setStatus(ConsolidationWindowStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ConsolidationWindowStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == ConsolidationWindowStatus.RETIRED;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ConsolidationWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("consolidation window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double netTotal() {
        return Math.round(((double) revision + ceiling) * 100.0) / 100.0;
    }

    public ConsolidationWindow copy() {
        return new ConsolidationWindow(
                code,
                label,
                revision,
                sequence,
                endsAt,
                valueDate,
                archived,
                invoiceRef,
                createdAt,
                segment,
                ceiling,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
