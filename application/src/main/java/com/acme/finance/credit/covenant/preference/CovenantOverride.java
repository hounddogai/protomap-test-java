package com.acme.finance.credit.covenant.preference;

import com.acme.finance.kit.text.Text;

/** A covenant override. Its code is unique within a tenant. */
public final class CovenantOverride {
    private String code;
    private final String label;
    private String notes;
    private final double principal;
    private int retries;
    private String timezone;
    private CovenantOverrideStatus status;

    public CovenantOverride(
            String code,
            String label,
            String notes,
            double principal,
            int retries,
            String timezone,
            CovenantOverrideStatus status) {
        this.code = code;
        this.label = label;
        this.notes = notes;
        this.principal = principal;
        this.retries = retries;
        this.timezone = timezone;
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

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public double getPrincipal() {
        return principal;
    }

    public int getRetries() {
        return retries;
    }

    public void setRetries(int retries) {
        this.retries = retries;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public CovenantOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(CovenantOverrideStatus status) {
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

    public boolean canMoveTo(CovenantOverrideStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == CovenantOverrideStatus.REVOKED || next == CovenantOverrideStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == CovenantOverrideStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(CovenantOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("covenant override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "covenant override", code);
    }

    public double weightedVolume() {
        return Math.round(principal * (double) retries * 100.0) / 100.0;
    }

    public CovenantOverride copy() {
        return new CovenantOverride(code, label, notes, principal, retries, timezone, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
