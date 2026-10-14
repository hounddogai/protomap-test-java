package com.acme.finance.closeops.journal.preference;

import com.acme.finance.kit.text.Text;

/** A fallback journal policy as the journal team keeps it. */
public final class FallbackJournalPolicy {
    private String code;
    private String label;
    private final double ceiling;
    private final int graceDays;
    private String unit;
    private FallbackJournalPolicyStatus status;

    public FallbackJournalPolicy(
            String code,
            String label,
            double ceiling,
            int graceDays,
            String unit,
            FallbackJournalPolicyStatus status) {
        this.code = code;
        this.label = label;
        this.ceiling = ceiling;
        this.graceDays = graceDays;
        this.unit = unit;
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

    public double getCeiling() {
        return ceiling;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public FallbackJournalPolicyStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackJournalPolicyStatus status) {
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

    public boolean canMoveTo(FallbackJournalPolicyStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == FallbackJournalPolicyStatus.COMPLETED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == FallbackJournalPolicyStatus.COMPLETED;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(FallbackJournalPolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback journal policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double weightedVolume() {
        return Math.round(ceiling * (double) graceDays * 100.0) / 100.0;
    }

    public FallbackJournalPolicy copy() {
        return new FallbackJournalPolicy(code, label, ceiling, graceDays, unit, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
