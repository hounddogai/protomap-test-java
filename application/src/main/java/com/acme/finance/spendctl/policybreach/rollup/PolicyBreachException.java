package com.acme.finance.spendctl.policybreach.rollup;

import com.acme.finance.kit.text.Text;

/** A policy breach exception as the policy breach team keeps it. */
public final class PolicyBreachException {
    private String code;
    private String label;
    private int revision;
    private final int valueDate;
    private int tenorDays;
    private PolicyBreachExceptionStatus status;

    public PolicyBreachException(
            String code,
            String label,
            int revision,
            int valueDate,
            int tenorDays,
            PolicyBreachExceptionStatus status) {
        this.code = code;
        this.label = label;
        this.revision = revision;
        this.valueDate = valueDate;
        this.tenorDays = tenorDays;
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

    public void setLabel(String label) {
        this.label = label;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public int getValueDate() {
        return valueDate;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public void setTenorDays(int tenorDays) {
        this.tenorDays = tenorDays;
    }

    public PolicyBreachExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(PolicyBreachExceptionStatus status) {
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

    public boolean canMoveTo(PolicyBreachExceptionStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == PolicyBreachExceptionStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(PolicyBreachExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("policy breach exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "policy breach exception", code);
    }

    public double effectiveVolume() {
        return Math.round((double) revision * (double) valueDate * 100.0) / 100.0;
    }

    public PolicyBreachException copy() {
        return new PolicyBreachException(code, label, revision, valueDate, tenorDays, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
