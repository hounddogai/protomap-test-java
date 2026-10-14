package com.acme.finance.spendctl.receipt.agreement;

import com.acme.finance.kit.text.Text;

/** A receipt checkpoint as the receipt team keeps it. */
public final class ReceiptCheckpoint {
    private final String code;
    private String title;
    private final boolean archived;
    private final double rate;
    private final int capacity;
    private ReceiptCheckpointStatus status;

    public ReceiptCheckpoint(
            String code,
            String title,
            boolean archived,
            double rate,
            int capacity,
            ReceiptCheckpointStatus status) {
        this.code = code;
        this.title = title;
        this.archived = archived;
        this.rate = rate;
        this.capacity = capacity;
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

    public boolean isArchived() {
        return archived;
    }

    public double getRate() {
        return rate;
    }

    public int getCapacity() {
        return capacity;
    }

    public ReceiptCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(ReceiptCheckpointStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ReceiptCheckpointStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == ReceiptCheckpointStatus.REVOKED;
            }
            case GRANTED -> {
                return next == ReceiptCheckpointStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == ReceiptCheckpointStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(ReceiptCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("receipt checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double projectedTotal() {
        return Math.round((rate + (double) capacity) * 100.0) / 100.0;
    }

    public ReceiptCheckpoint copy() {
        return new ReceiptCheckpoint(code, title, archived, rate, capacity, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
