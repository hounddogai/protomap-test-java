package com.acme.finance.regreport.validation.claim;

import com.acme.finance.kit.text.Text;

/** The record of a global validation digest and its current status. */
public final class GlobalValidationDigest {
    private final String code;
    private final String name;
    private final String ownerId;
    private final String glAccount;
    private final String label;
    private final double ratio;
    private final int capacity;
    private final String description;
    private GlobalValidationDigestStatus status;

    public GlobalValidationDigest(
            String code,
            String name,
            String ownerId,
            String glAccount,
            String label,
            double ratio,
            int capacity,
            String description,
            GlobalValidationDigestStatus status) {
        this.code = code;
        this.name = name;
        this.ownerId = ownerId;
        this.glAccount = glAccount;
        this.label = label;
        this.ratio = ratio;
        this.capacity = capacity;
        this.description = description;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getLabel() {
        return label;
    }

    public double getRatio() {
        return ratio;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getDescription() {
        return description;
    }

    public GlobalValidationDigestStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalValidationDigestStatus status) {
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

    public boolean canMoveTo(GlobalValidationDigestStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case READY -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == GlobalValidationDigestStatus.DRAINING || next == GlobalValidationDigestStatus.STOPPED;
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

    public void moveTo(GlobalValidationDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global validation digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, name);
    }

    public double adjustedValue() {
        return Math.round(((double) capacity - ratio) * 100.0) / 100.0;
    }

    public GlobalValidationDigest copy() {
        return new GlobalValidationDigest(code, name, ownerId, glAccount, label, ratio, capacity, description, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
