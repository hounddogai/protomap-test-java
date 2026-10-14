package com.acme.finance.regreport.attestation.schedule;

import com.acme.finance.kit.text.Text;

/** A attestation ledger. Its code is unique within a tenant. */
public final class AttestationLedger {
    private String code;
    private String name;
    private final int durationMinutes;
    private final boolean active;
    private final String segment;
    private double ceiling;
    private String unit;
    private final String ownerId;
    private double exposure;
    private AttestationLedgerStatus status;

    public AttestationLedger(
            String code,
            String name,
            int durationMinutes,
            boolean active,
            String segment,
            double ceiling,
            String unit,
            String ownerId,
            double exposure,
            AttestationLedgerStatus status) {
        this.code = code;
        this.name = name;
        this.durationMinutes = durationMinutes;
        this.active = active;
        this.segment = segment;
        this.ceiling = ceiling;
        this.unit = unit;
        this.ownerId = ownerId;
        this.exposure = exposure;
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

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public boolean isActive() {
        return active;
    }

    public String getSegment() {
        return segment;
    }

    public double getCeiling() {
        return ceiling;
    }

    public void setCeiling(double ceiling) {
        this.ceiling = ceiling;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public double getExposure() {
        return exposure;
    }

    public void setExposure(double exposure) {
        this.exposure = exposure;
    }

    public AttestationLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(AttestationLedgerStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(AttestationLedgerStatus next) {
        switch (status) {
            case OPEN -> {
                return next == AttestationLedgerStatus.IN_REVIEW || next == AttestationLedgerStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(AttestationLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("attestation ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double adjustedLoad() {
        return Math.round((ceiling - (double) durationMinutes) * 100.0) / 100.0;
    }

    public AttestationLedger copy() {
        return new AttestationLedger(
                code,
                name,
                durationMinutes,
                active,
                segment,
                ceiling,
                unit,
                ownerId,
                exposure,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
