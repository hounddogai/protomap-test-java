package com.acme.finance.taxops.nexus.baseline;

import com.acme.finance.kit.text.Text;

/** One nexus segment, with what the planners need to act on it. */
public final class NexusSegment {
    private final String code;
    private final String name;
    private final int quantity;
    private final double rate;
    private int batchSize;
    private int expiresAt;
    private String invoiceRef;
    private NexusSegmentStatus status;

    public NexusSegment(
            String code,
            String name,
            int quantity,
            double rate,
            int batchSize,
            int expiresAt,
            String invoiceRef,
            NexusSegmentStatus status) {
        this.code = code;
        this.name = name;
        this.quantity = quantity;
        this.rate = rate;
        this.batchSize = batchSize;
        this.expiresAt = expiresAt;
        this.invoiceRef = invoiceRef;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getRate() {
        return rate;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public void setBatchSize(int batchSize) {
        this.batchSize = batchSize;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public NexusSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(NexusSegmentStatus status) {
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

    public boolean canMoveTo(NexusSegmentStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(NexusSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("nexus segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double projectedVolume() {
        return Math.round((double) quantity * (double) expiresAt * 100.0) / 100.0;
    }

    public NexusSegment copy() {
        return new NexusSegment(code, name, quantity, rate, batchSize, expiresAt, invoiceRef, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
