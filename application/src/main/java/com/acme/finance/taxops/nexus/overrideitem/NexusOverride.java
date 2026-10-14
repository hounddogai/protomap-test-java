package com.acme.finance.taxops.nexus.overrideitem;

import com.acme.finance.kit.text.Text;

/** A nexus override as the nexus team keeps it. */
public final class NexusOverride {
    private String code;
    private final String name;
    private String phone;
    private final double maximum;
    private final double interestRate;
    private int sequence;
    private NexusOverrideStatus status;

    public NexusOverride(
            String code,
            String name,
            String phone,
            double maximum,
            double interestRate,
            int sequence,
            NexusOverrideStatus status) {
        this.code = code;
        this.name = name;
        this.phone = phone;
        this.maximum = maximum;
        this.interestRate = interestRate;
        this.sequence = sequence;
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

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public double getMaximum() {
        return maximum;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public NexusOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(NexusOverrideStatus status) {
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

    public boolean canMoveTo(NexusOverrideStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == NexusOverrideStatus.REJECTED || next == NexusOverrideStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == NexusOverrideStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(NexusOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("nexus override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double effectiveExposure() {
        return Math.round((maximum + (double) sequence) * 100.0) / 100.0;
    }

    public NexusOverride copy() {
        return new NexusOverride(code, name, phone, maximum, interestRate, sequence, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
