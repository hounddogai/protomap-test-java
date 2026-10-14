package com.acme.finance.revrec.contract.segment;

import com.acme.finance.kit.text.Text;

/** The record of a lenient contract segment and its current status. */
public final class LenientContractSegment {
    private final String code;
    private String title;
    private final boolean pinned;
    private double weight;
    private String invoiceRef;
    private int valueDate;
    private final int limit;
    private LenientContractSegmentStatus status;

    public LenientContractSegment(
            String code,
            String title,
            boolean pinned,
            double weight,
            String invoiceRef,
            int valueDate,
            int limit,
            LenientContractSegmentStatus status) {
        this.code = code;
        this.title = title;
        this.pinned = pinned;
        this.weight = weight;
        this.invoiceRef = invoiceRef;
        this.valueDate = valueDate;
        this.limit = limit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public boolean isPinned() {
        return pinned;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public int getValueDate() {
        return valueDate;
    }

    public void setValueDate(int valueDate) {
        this.valueDate = valueDate;
    }

    public int getLimit() {
        return limit;
    }

    public LenientContractSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(LenientContractSegmentStatus status) {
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

    public boolean canMoveTo(LenientContractSegmentStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == LenientContractSegmentStatus.IN_PROGRESS || next == LenientContractSegmentStatus.COMPLETED;
            }
            case IN_PROGRESS -> {
                return next == LenientContractSegmentStatus.COMPLETED;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(LenientContractSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient contract segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double projectedVolume() {
        return Math.round((weight + (double) limit) * 100.0) / 100.0;
    }

    public LenientContractSegment copy() {
        return new LenientContractSegment(code, title, pinned, weight, invoiceRef, valueDate, limit, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
