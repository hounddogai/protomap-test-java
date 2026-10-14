package com.acme.finance.taxops.nexus.schedule;

import com.acme.finance.kit.text.Text;

/** A nexus batch as the nexus team keeps it. */
public final class NexusBatch {
    private final String code;
    private final String name;
    private final double exposure;
    private final String phone;
    private final int retries;
    private final double cost;
    private NexusBatchStatus status;

    public NexusBatch(
            String code,
            String name,
            double exposure,
            String phone,
            int retries,
            double cost,
            NexusBatchStatus status) {
        this.code = code;
        this.name = name;
        this.exposure = exposure;
        this.phone = phone;
        this.retries = retries;
        this.cost = cost;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getExposure() {
        return exposure;
    }

    public String getPhone() {
        return phone;
    }

    public int getRetries() {
        return retries;
    }

    public double getCost() {
        return cost;
    }

    public NexusBatchStatus getStatus() {
        return status;
    }

    public void setStatus(NexusBatchStatus status) {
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

    public boolean canMoveTo(NexusBatchStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == NexusBatchStatus.SCHEDULED || next == NexusBatchStatus.CANCELLED;
            }
            case SCHEDULED -> {
                return next == NexusBatchStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == NexusBatchStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(NexusBatchStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("nexus batch %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "nexus batch", code);
    }

    public double weightedVolume() {
        return Math.round(((double) retries - exposure) * 100.0) / 100.0;
    }

    public NexusBatch copy() {
        return new NexusBatch(code, name, exposure, phone, retries, cost, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
