package com.acme.finance.revrec.deferral.assignment;

import com.acme.finance.kit.text.Text;

/** A deferral rollup as the deferral team keeps it. */
public final class DeferralRollup {
    private String code;
    private final String label;
    private final String notes;
    private final double principal;
    private final String segment;
    private DeferralRollupStatus status;

    public DeferralRollup(
            String code,
            String label,
            String notes,
            double principal,
            String segment,
            DeferralRollupStatus status) {
        this.code = code;
        this.label = label;
        this.notes = notes;
        this.principal = principal;
        this.segment = segment;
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

    public double getPrincipal() {
        return principal;
    }

    public String getSegment() {
        return segment;
    }

    public DeferralRollupStatus getStatus() {
        return status;
    }

    public void setStatus(DeferralRollupStatus status) {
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

    public boolean canMoveTo(DeferralRollupStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == DeferralRollupStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(DeferralRollupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("deferral rollup %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double measuredValue() {
        return principal;
    }

    public DeferralRollup copy() {
        return new DeferralRollup(code, label, notes, principal, segment, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
