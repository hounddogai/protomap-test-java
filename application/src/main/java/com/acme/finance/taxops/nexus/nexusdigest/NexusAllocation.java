package com.acme.finance.taxops.nexus.nexusdigest;

import com.acme.finance.kit.text.Text;

/** A nexus allocation. Its code is unique within a tenant. */
public final class NexusAllocation {
    private final String code;
    private final String name;
    private final int quantity;
    private final double discount;
    private final String summary;
    private NexusAllocationStatus status;

    public NexusAllocation(
            String code,
            String name,
            int quantity,
            double discount,
            String summary,
            NexusAllocationStatus status) {
        this.code = code;
        this.name = name;
        this.quantity = quantity;
        this.discount = discount;
        this.summary = summary;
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

    public double getDiscount() {
        return discount;
    }

    public String getSummary() {
        return summary;
    }

    public NexusAllocationStatus getStatus() {
        return status;
    }

    public void setStatus(NexusAllocationStatus status) {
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

    public boolean canMoveTo(NexusAllocationStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == NexusAllocationStatus.APPROVED;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(NexusAllocationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("nexus allocation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double adjustedValue() {
        return Math.round(discount * (double) quantity * 100.0) / 100.0;
    }

    public NexusAllocation copy() {
        return new NexusAllocation(code, name, quantity, discount, summary, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
