package com.acme.finance.regreport.attestation.allocation;

import com.acme.finance.kit.text.Text;

/** The record of a attestation rule and its current status. */
public final class AttestationRule {
    private final String code;
    private final String name;
    private final String glAccount;
    private final String timezone;
    private final double threshold;
    private final double minimum;
    private AttestationRuleStatus status;

    public AttestationRule(
            String code,
            String name,
            String glAccount,
            String timezone,
            double threshold,
            double minimum,
            AttestationRuleStatus status) {
        this.code = code;
        this.name = name;
        this.glAccount = glAccount;
        this.timezone = timezone;
        this.threshold = threshold;
        this.minimum = minimum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getTimezone() {
        return timezone;
    }

    public double getThreshold() {
        return threshold;
    }

    public double getMinimum() {
        return minimum;
    }

    public AttestationRuleStatus getStatus() {
        return status;
    }

    public void setStatus(AttestationRuleStatus status) {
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

    public boolean canMoveTo(AttestationRuleStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == AttestationRuleStatus.COMPLETED || next == AttestationRuleStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                return next == AttestationRuleStatus.COMPLETED || next == AttestationRuleStatus.CANCELLED;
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

    public void moveTo(AttestationRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("attestation rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "attestation rule", code);
    }

    public double netLoad() {
        return Math.round(minimum * threshold * 100.0) / 100.0;
    }

    public AttestationRule copy() {
        return new AttestationRule(code, name, glAccount, timezone, threshold, minimum, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
