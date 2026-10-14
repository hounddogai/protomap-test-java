package com.acme.finance.spendctl.vendorspend.draft;

import com.acme.finance.kit.text.Text;

/** A vendor spend snapshot. Its code is unique within a tenant. */
public final class VendorSpendSnapshot {
    private final String code;
    private final String label;
    private final double rate;
    private final String description;
    private int version;
    private final double maximum;
    private final String invoiceRef;
    private final int quantity;
    private VendorSpendSnapshotStatus status;

    public VendorSpendSnapshot(
            String code,
            String label,
            double rate,
            String description,
            int version,
            double maximum,
            String invoiceRef,
            int quantity,
            VendorSpendSnapshotStatus status) {
        this.code = code;
        this.label = label;
        this.rate = rate;
        this.description = description;
        this.version = version;
        this.maximum = maximum;
        this.invoiceRef = invoiceRef;
        this.quantity = quantity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getRate() {
        return rate;
    }

    public String getDescription() {
        return description;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public double getMaximum() {
        return maximum;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public int getQuantity() {
        return quantity;
    }

    public VendorSpendSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(VendorSpendSnapshotStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(VendorSpendSnapshotStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == VendorSpendSnapshotStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(VendorSpendSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("vendor spend snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "vendor spend snapshot", code);
    }

    public double effectiveExposure() {
        return Math.round((double) version * maximum * 100.0) / 100.0;
    }

    public VendorSpendSnapshot copy() {
        return new VendorSpendSnapshot(code, label, rate, description, version, maximum, invoiceRef, quantity, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
