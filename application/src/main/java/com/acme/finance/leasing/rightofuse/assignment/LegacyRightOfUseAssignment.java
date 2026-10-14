package com.acme.finance.leasing.rightofuse.assignment;

import com.acme.finance.kit.text.Text;

/** A legacy right of use assignment. Its code is unique within a tenant. */
public final class LegacyRightOfUseAssignment {
    private String code;
    private final String name;
    private double fxRate;
    private final String externalRef;
    private final boolean pinned;
    private LegacyRightOfUseAssignmentStatus status;

    public LegacyRightOfUseAssignment(
            String code,
            String name,
            double fxRate,
            String externalRef,
            boolean pinned,
            LegacyRightOfUseAssignmentStatus status) {
        this.code = code;
        this.name = name;
        this.fxRate = fxRate;
        this.externalRef = externalRef;
        this.pinned = pinned;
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

    public double getFxRate() {
        return fxRate;
    }

    public void setFxRate(double fxRate) {
        this.fxRate = fxRate;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public boolean isPinned() {
        return pinned;
    }

    public LegacyRightOfUseAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyRightOfUseAssignmentStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LegacyRightOfUseAssignmentStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == LegacyRightOfUseAssignmentStatus.ACTIVE;
            }
            case PENDING -> {
                return next == LegacyRightOfUseAssignmentStatus.ACTIVE || next == LegacyRightOfUseAssignmentStatus.CLOSED;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(LegacyRightOfUseAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy right of use assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double measuredValue() {
        return fxRate;
    }

    public LegacyRightOfUseAssignment copy() {
        return new LegacyRightOfUseAssignment(code, name, fxRate, externalRef, pinned, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
