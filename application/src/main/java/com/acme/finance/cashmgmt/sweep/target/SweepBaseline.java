package com.acme.finance.cashmgmt.sweep.target;

import com.acme.finance.kit.text.Text;

/** A sweep baseline as the sweep team keeps it. */
public final class SweepBaseline {
    private final String code;
    private final String label;
    private final double exposure;
    private final String currency;
    private final String checksum;
    private final String description;
    private final String ownerId;
    private final String glAccount;
    private final String contactEmail;
    private SweepBaselineStatus status;

    public SweepBaseline(
            String code,
            String label,
            double exposure,
            String currency,
            String checksum,
            String description,
            String ownerId,
            String glAccount,
            String contactEmail,
            SweepBaselineStatus status) {
        this.code = code;
        this.label = label;
        this.exposure = exposure;
        this.currency = currency;
        this.checksum = checksum;
        this.description = description;
        this.ownerId = ownerId;
        this.glAccount = glAccount;
        this.contactEmail = contactEmail;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getExposure() {
        return exposure;
    }

    public String getCurrency() {
        return currency;
    }

    public String getChecksum() {
        return checksum;
    }

    public String getDescription() {
        return description;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public SweepBaselineStatus getStatus() {
        return status;
    }

    public void setStatus(SweepBaselineStatus status) {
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

    public boolean canMoveTo(SweepBaselineStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case READY, DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(SweepBaselineStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("sweep baseline %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double measuredValue() {
        return exposure;
    }

    public SweepBaseline copy() {
        return new SweepBaseline(
                code,
                label,
                exposure,
                currency,
                checksum,
                description,
                ownerId,
                glAccount,
                contactEmail,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
