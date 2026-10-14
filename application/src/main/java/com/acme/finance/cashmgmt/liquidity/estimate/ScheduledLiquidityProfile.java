package com.acme.finance.cashmgmt.liquidity.estimate;

import com.acme.finance.kit.text.Text;

/** A scheduled liquidity profile. Its code is unique within a tenant. */
public final class ScheduledLiquidityProfile {
    private final String code;
    private String name;
    private final boolean active;
    private int sequence;
    private String invoiceRef;
    private String checksum;
    private final double discount;
    private ScheduledLiquidityProfileStatus status;

    public ScheduledLiquidityProfile(
            String code,
            String name,
            boolean active,
            int sequence,
            String invoiceRef,
            String checksum,
            double discount,
            ScheduledLiquidityProfileStatus status) {
        this.code = code;
        this.name = name;
        this.active = active;
        this.sequence = sequence;
        this.invoiceRef = invoiceRef;
        this.checksum = checksum;
        this.discount = discount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isActive() {
        return active;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public double getDiscount() {
        return discount;
    }

    public ScheduledLiquidityProfileStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledLiquidityProfileStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ScheduledLiquidityProfileStatus next) {
        switch (status) {
            case NEW -> {
                return next == ScheduledLiquidityProfileStatus.QUEUED || next == ScheduledLiquidityProfileStatus.FAILED;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == ScheduledLiquidityProfileStatus.DONE;
            }
            case DONE -> {
                return next == ScheduledLiquidityProfileStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(ScheduledLiquidityProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled liquidity profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double effectiveExposure() {
        return Math.round((double) sequence * discount * 100.0) / 100.0;
    }

    public ScheduledLiquidityProfile copy() {
        return new ScheduledLiquidityProfile(code, name, active, sequence, invoiceRef, checksum, discount, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
