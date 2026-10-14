package com.acme.finance.investor.allocation.allocationadjustment;

import com.acme.finance.kit.text.Text;

/** The record of a allocation group and its current status. */
public final class AllocationGroup {
    private String code;
    private String label;
    private String invoiceRef;
    private final boolean active;
    private final boolean approved;
    private double discount;
    private AllocationGroupStatus status;

    public AllocationGroup(
            String code,
            String label,
            String invoiceRef,
            boolean active,
            boolean approved,
            double discount,
            AllocationGroupStatus status) {
        this.code = code;
        this.label = label;
        this.invoiceRef = invoiceRef;
        this.active = active;
        this.approved = approved;
        this.discount = discount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public boolean isActive() {
        return active;
    }

    public boolean isApproved() {
        return approved;
    }

    public double getDiscount() {
        return discount;
    }

    public void setDiscount(double discount) {
        this.discount = discount;
    }

    public AllocationGroupStatus getStatus() {
        return status;
    }

    public void setStatus(AllocationGroupStatus status) {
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

    public boolean canMoveTo(AllocationGroupStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == AllocationGroupStatus.PUBLISHED || next == AllocationGroupStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == AllocationGroupStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(AllocationGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("allocation group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "allocation group", code);
    }

    public double measuredValue() {
        return discount;
    }

    public AllocationGroup copy() {
        return new AllocationGroup(code, label, invoiceRef, active, approved, discount, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
