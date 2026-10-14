package com.acme.finance.leasing.renewal.renewalproposal;

import com.acme.finance.kit.text.Text;

/** A scheduled renewal rollup as the renewal team keeps it. */
public final class ScheduledRenewalRollup {
    private String code;
    private final String label;
    private final int tenorDays;
    private String externalRef;
    private int attempts;
    private final double minimum;
    private int version;
    private String source;
    private ScheduledRenewalRollupStatus status;

    public ScheduledRenewalRollup(
            String code,
            String label,
            int tenorDays,
            String externalRef,
            int attempts,
            double minimum,
            int version,
            String source,
            ScheduledRenewalRollupStatus status) {
        this.code = code;
        this.label = label;
        this.tenorDays = tenorDays;
        this.externalRef = externalRef;
        this.attempts = attempts;
        this.minimum = minimum;
        this.version = version;
        this.source = source;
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

    public int getTenorDays() {
        return tenorDays;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public int getAttempts() {
        return attempts;
    }

    public void setAttempts(int attempts) {
        this.attempts = attempts;
    }

    public double getMinimum() {
        return minimum;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public ScheduledRenewalRollupStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledRenewalRollupStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ScheduledRenewalRollupStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ScheduledRenewalRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled renewal rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double netLoad() {
        return Math.round((minimum - (double) attempts) * 100.0) / 100.0;
    }

    public ScheduledRenewalRollup copy() {
        return new ScheduledRenewalRollup(
                code,
                label,
                tenorDays,
                externalRef,
                attempts,
                minimum,
                version,
                source,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
