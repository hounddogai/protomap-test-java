package com.acme.finance.spendctl.vendorspend.summary;

import com.acme.finance.kit.text.Text;

/** A vendor spend assignment. Its code is unique within a tenant. */
public final class VendorSpendAssignment {
    private final String code;
    private final String title;
    private final String unit;
    private final double cost;
    private final int attempts;
    private final String invoiceRef;
    private final boolean approved;
    private final int limit;
    private final boolean archived;
    private VendorSpendAssignmentStatus status;

    public VendorSpendAssignment(
            String code,
            String title,
            String unit,
            double cost,
            int attempts,
            String invoiceRef,
            boolean approved,
            int limit,
            boolean archived,
            VendorSpendAssignmentStatus status) {
        this.code = code;
        this.title = title;
        this.unit = unit;
        this.cost = cost;
        this.attempts = attempts;
        this.invoiceRef = invoiceRef;
        this.approved = approved;
        this.limit = limit;
        this.archived = archived;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getUnit() {
        return unit;
    }

    public double getCost() {
        return cost;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public boolean isApproved() {
        return approved;
    }

    public int getLimit() {
        return limit;
    }

    public boolean isArchived() {
        return archived;
    }

    public VendorSpendAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(VendorSpendAssignmentStatus status) {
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

    public boolean canMoveTo(VendorSpendAssignmentStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == VendorSpendAssignmentStatus.COMPLETED || next == VendorSpendAssignmentStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == VendorSpendAssignmentStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(VendorSpendAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("vendor spend assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "vendor spend assignment", code);
    }

    public double effectiveVolume() {
        return Math.round(((double) limit - cost) * 100.0) / 100.0;
    }

    public VendorSpendAssignment copy() {
        return new VendorSpendAssignment(
                code,
                title,
                unit,
                cost,
                attempts,
                invoiceRef,
                approved,
                limit,
                archived,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
