package com.acme.finance.cashmgmt.sweep.policy;

import com.acme.finance.kit.text.Text;

/** One primary sweep policy, with what the planners need to act on it. */
public final class PrimarySweepPolicy {
    private final String code;
    private String label;
    private String timezone;
    private final double exposure;
    private final boolean approved;
    private final double cost;
    private final int attempts;
    private final double fxRate;
    private String phone;
    private final String summary;
    private PrimarySweepPolicyStatus status;

    public PrimarySweepPolicy(
            String code,
            String label,
            String timezone,
            double exposure,
            boolean approved,
            double cost,
            int attempts,
            double fxRate,
            String phone,
            String summary,
            PrimarySweepPolicyStatus status) {
        this.code = code;
        this.label = label;
        this.timezone = timezone;
        this.exposure = exposure;
        this.approved = approved;
        this.cost = cost;
        this.attempts = attempts;
        this.fxRate = fxRate;
        this.phone = phone;
        this.summary = summary;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getTimezone() {
        return timezone;
    }

    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }

    public double getExposure() {
        return exposure;
    }

    public boolean isApproved() {
        return approved;
    }

    public double getCost() {
        return cost;
    }

    public int getAttempts() {
        return attempts;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getSummary() {
        return summary;
    }

    public PrimarySweepPolicyStatus getStatus() {
        return status;
    }

    public void setStatus(PrimarySweepPolicyStatus status) {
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

    public boolean canMoveTo(PrimarySweepPolicyStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == PrimarySweepPolicyStatus.REVOKED || next == PrimarySweepPolicyStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == PrimarySweepPolicyStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(PrimarySweepPolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary sweep policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "primary sweep policy", code);
    }

    public double weightedValue() {
        return Math.round((cost - exposure) * 100.0) / 100.0;
    }

    public PrimarySweepPolicy copy() {
        return new PrimarySweepPolicy(
                code,
                label,
                timezone,
                exposure,
                approved,
                cost,
                attempts,
                fxRate,
                phone,
                summary,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
