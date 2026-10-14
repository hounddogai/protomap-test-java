package com.acme.finance.investor.allocation.allocationadjustment;

import com.acme.finance.kit.text.Text;

/** A primary allocation adjustment. Its code is unique within a tenant. */
public final class PrimaryAllocationAdjustment {
    private String code;
    private String name;
    private String channel;
    private final boolean visible;
    private final int attempts;
    private PrimaryAllocationAdjustmentStatus status;

    public PrimaryAllocationAdjustment(
            String code,
            String name,
            String channel,
            boolean visible,
            int attempts,
            PrimaryAllocationAdjustmentStatus status) {
        this.code = code;
        this.name = name;
        this.channel = channel;
        this.visible = visible;
        this.attempts = attempts;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public boolean isVisible() {
        return visible;
    }

    public int getAttempts() {
        return attempts;
    }

    public PrimaryAllocationAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryAllocationAdjustmentStatus status) {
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

    public boolean canMoveTo(PrimaryAllocationAdjustmentStatus next) {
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
                return next == PrimaryAllocationAdjustmentStatus.PUBLISHED || next == PrimaryAllocationAdjustmentStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == PrimaryAllocationAdjustmentStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(PrimaryAllocationAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary allocation adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double measuredValue() {
        return (double) attempts;
    }

    public PrimaryAllocationAdjustment copy() {
        return new PrimaryAllocationAdjustment(code, name, channel, visible, attempts, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
