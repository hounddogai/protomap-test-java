package com.acme.finance.taxops.taxreturn.review;

import com.acme.finance.kit.text.Text;

/** The record of a tax return bundle and its current status. */
public final class TaxReturnBundle {
    private final String code;
    private final String label;
    private final int quantity;
    private int revision;
    private final boolean pinned;
    private TaxReturnBundleStatus status;

    public TaxReturnBundle(
            String code,
            String label,
            int quantity,
            int revision,
            boolean pinned,
            TaxReturnBundleStatus status) {
        this.code = code;
        this.label = label;
        this.quantity = quantity;
        this.revision = revision;
        this.pinned = pinned;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public boolean isPinned() {
        return pinned;
    }

    public TaxReturnBundleStatus getStatus() {
        return status;
    }

    public void setStatus(TaxReturnBundleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(TaxReturnBundleStatus next) {
        switch (status) {
            case IDLE -> {
                return next == TaxReturnBundleStatus.READY;
            }
            case WARMING -> {
                return next == TaxReturnBundleStatus.DRAINING || next == TaxReturnBundleStatus.STOPPED;
            }
            case READY -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(TaxReturnBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax return bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double projectedTotal() {
        return Math.round(((double) revision + (double) quantity) * 100.0) / 100.0;
    }

    public TaxReturnBundle copy() {
        return new TaxReturnBundle(code, label, quantity, revision, pinned, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
