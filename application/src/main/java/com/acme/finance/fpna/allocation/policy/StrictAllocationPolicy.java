package com.acme.finance.fpna.allocation.policy;

import com.acme.finance.kit.text.Text;

/** A strict allocation policy as the allocation team keeps it. */
public final class StrictAllocationPolicy {
    private final String code;
    private final String name;
    private final String label;
    private final boolean archived;
    private final int quantity;
    private final double exposure;
    private final String externalRef;
    private final double discount;
    private StrictAllocationPolicyStatus status;

    public StrictAllocationPolicy(
            String code,
            String name,
            String label,
            boolean archived,
            int quantity,
            double exposure,
            String externalRef,
            double discount,
            StrictAllocationPolicyStatus status) {
        this.code = code;
        this.name = name;
        this.label = label;
        this.archived = archived;
        this.quantity = quantity;
        this.exposure = exposure;
        this.externalRef = externalRef;
        this.discount = discount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getLabel() {
        return label;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getExposure() {
        return exposure;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public double getDiscount() {
        return discount;
    }

    public StrictAllocationPolicyStatus getStatus() {
        return status;
    }

    public void setStatus(StrictAllocationPolicyStatus status) {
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

    public boolean canMoveTo(StrictAllocationPolicyStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == StrictAllocationPolicyStatus.GRANTED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(StrictAllocationPolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict allocation policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, name);
    }

    public double adjustedLoad() {
        return Math.round(((double) quantity + discount) * 100.0) / 100.0;
    }

    public StrictAllocationPolicy copy() {
        return new StrictAllocationPolicy(
                code,
                name,
                label,
                archived,
                quantity,
                exposure,
                externalRef,
                discount,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
