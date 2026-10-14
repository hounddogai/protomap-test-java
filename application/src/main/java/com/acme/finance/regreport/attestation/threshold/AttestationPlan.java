package com.acme.finance.regreport.attestation.threshold;

import com.acme.finance.kit.text.Text;

/** The record of a attestation plan and its current status. */
public final class AttestationPlan {
    private String code;
    private String name;
    private final int capacity;
    private int batchSize;
    private final String channel;
    private AttestationPlanStatus status;

    public AttestationPlan(
            String code,
            String name,
            int capacity,
            int batchSize,
            String channel,
            AttestationPlanStatus status) {
        this.code = code;
        this.name = name;
        this.capacity = capacity;
        this.batchSize = batchSize;
        this.channel = channel;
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

    public int getCapacity() {
        return capacity;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public void setBatchSize(int batchSize) {
        this.batchSize = batchSize;
    }

    public String getChannel() {
        return channel;
    }

    public AttestationPlanStatus getStatus() {
        return status;
    }

    public void setStatus(AttestationPlanStatus status) {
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

    public boolean canMoveTo(AttestationPlanStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == AttestationPlanStatus.FAILED;
            }
            case RUNNING -> {
                return next == AttestationPlanStatus.DONE || next == AttestationPlanStatus.FAILED;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(AttestationPlanStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("attestation plan %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "attestation plan", code);
    }

    public double netVolume() {
        return Math.round(((double) batchSize - (double) capacity) * 100.0) / 100.0;
    }

    public AttestationPlan copy() {
        return new AttestationPlan(code, name, capacity, batchSize, channel, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
