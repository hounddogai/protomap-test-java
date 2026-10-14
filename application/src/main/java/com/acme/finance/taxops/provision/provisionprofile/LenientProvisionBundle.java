package com.acme.finance.taxops.provision.provisionprofile;

import com.acme.finance.kit.text.Text;

/** A lenient provision bundle as the provision team keeps it. */
public final class LenientProvisionBundle {
    private final String code;
    private final String name;
    private final double ratio;
    private final String notes;
    private final double ceiling;
    private LenientProvisionBundleStatus status;

    public LenientProvisionBundle(
            String code,
            String name,
            double ratio,
            String notes,
            double ceiling,
            LenientProvisionBundleStatus status) {
        this.code = code;
        this.name = name;
        this.ratio = ratio;
        this.notes = notes;
        this.ceiling = ceiling;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getRatio() {
        return ratio;
    }

    public String getNotes() {
        return notes;
    }

    public double getCeiling() {
        return ceiling;
    }

    public LenientProvisionBundleStatus getStatus() {
        return status;
    }

    public void setStatus(LenientProvisionBundleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LenientProvisionBundleStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == LenientProvisionBundleStatus.GRANTED || next == LenientProvisionBundleStatus.EXPIRED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(LenientProvisionBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient provision bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double projectedExposure() {
        return Math.round((ratio - ceiling) * 100.0) / 100.0;
    }

    public LenientProvisionBundle copy() {
        return new LenientProvisionBundle(code, name, ratio, notes, ceiling, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
