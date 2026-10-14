package com.acme.finance.regreport.attestation.group;

import com.acme.finance.kit.text.Text;

/** One scheduled attestation baseline, with what the planners need to act on it. */
public final class ScheduledAttestationBaseline {
    private String code;
    private String label;
    private String title;
    private final double exposure;
    private int graceDays;
    private ScheduledAttestationBaselineStatus status;

    public ScheduledAttestationBaseline(
            String code,
            String label,
            String title,
            double exposure,
            int graceDays,
            ScheduledAttestationBaselineStatus status) {
        this.code = code;
        this.label = label;
        this.title = title;
        this.exposure = exposure;
        this.graceDays = graceDays;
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

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getExposure() {
        return exposure;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public void setGraceDays(int graceDays) {
        this.graceDays = graceDays;
    }

    public ScheduledAttestationBaselineStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledAttestationBaselineStatus status) {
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

    public boolean canMoveTo(ScheduledAttestationBaselineStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == ScheduledAttestationBaselineStatus.GRANTED;
            }
            case GRANTED -> {
                return next == ScheduledAttestationBaselineStatus.REVOKED || next == ScheduledAttestationBaselineStatus.EXPIRED;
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

    public void moveTo(ScheduledAttestationBaselineStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled attestation baseline %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "scheduled attestation baseline", code);
    }

    public double projectedExposure() {
        return Math.round(((double) graceDays + exposure) * 100.0) / 100.0;
    }

    public ScheduledAttestationBaseline copy() {
        return new ScheduledAttestationBaseline(code, label, title, exposure, graceDays, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
