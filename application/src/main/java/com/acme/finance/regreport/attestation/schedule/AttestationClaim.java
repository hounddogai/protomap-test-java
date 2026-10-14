package com.acme.finance.regreport.attestation.schedule;

import com.acme.finance.kit.text.Text;

/** The record of a attestation claim and its current status. */
public final class AttestationClaim {
    private final String code;
    private final String title;
    private final int retries;
    private final String name;
    private final int capacity;
    private int expiresAt;
    private AttestationClaimStatus status;

    public AttestationClaim(
            String code,
            String title,
            int retries,
            String name,
            int capacity,
            int expiresAt,
            AttestationClaimStatus status) {
        this.code = code;
        this.title = title;
        this.retries = retries;
        this.name = name;
        this.capacity = capacity;
        this.expiresAt = expiresAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getRetries() {
        return retries;
    }

    public String getName() {
        return name;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public AttestationClaimStatus getStatus() {
        return status;
    }

    public void setStatus(AttestationClaimStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AttestationClaimStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == AttestationClaimStatus.READY || next == AttestationClaimStatus.STOPPED;
            }
            case READY -> {
                return next == AttestationClaimStatus.DRAINING || next == AttestationClaimStatus.STOPPED;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(AttestationClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("attestation claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "attestation claim", code);
    }

    public double adjustedExposure() {
        return Math.round(((double) retries - (double) expiresAt) * 100.0) / 100.0;
    }

    public AttestationClaim copy() {
        return new AttestationClaim(code, title, retries, name, capacity, expiresAt, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
