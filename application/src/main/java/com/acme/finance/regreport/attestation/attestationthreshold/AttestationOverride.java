package com.acme.finance.regreport.attestation.attestationthreshold;

import com.acme.finance.kit.text.Text;

/** The record of a attestation override and its current status. */
public final class AttestationOverride {
    private String code;
    private final String label;
    private final int durationMinutes;
    private final int batchSize;
    private int capacity;
    private String currency;
    private final double ratio;
    private String notes;
    private final int quantity;
    private int expiresAt;
    private final int startsAt;
    private AttestationOverrideStatus status;

    public AttestationOverride(
            String code,
            String label,
            int durationMinutes,
            int batchSize,
            int capacity,
            String currency,
            double ratio,
            String notes,
            int quantity,
            int expiresAt,
            int startsAt,
            AttestationOverrideStatus status) {
        this.code = code;
        this.label = label;
        this.durationMinutes = durationMinutes;
        this.batchSize = batchSize;
        this.capacity = capacity;
        this.currency = currency;
        this.ratio = ratio;
        this.notes = notes;
        this.quantity = quantity;
        this.expiresAt = expiresAt;
        this.startsAt = startsAt;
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

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public double getRatio() {
        return ratio;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public AttestationOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(AttestationOverrideStatus status) {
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

    public boolean canMoveTo(AttestationOverrideStatus next) {
        switch (status) {
            case NEW -> {
                return next == AttestationOverrideStatus.DONE || next == AttestationOverrideStatus.FAILED;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(AttestationOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("attestation override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "attestation override", code);
    }

    public double adjustedValue() {
        return Math.round(((double) startsAt + (double) quantity) * 100.0) / 100.0;
    }

    public AttestationOverride copy() {
        return new AttestationOverride(
                code,
                label,
                durationMinutes,
                batchSize,
                capacity,
                currency,
                ratio,
                notes,
                quantity,
                expiresAt,
                startsAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
