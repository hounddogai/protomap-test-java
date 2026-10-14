package com.acme.finance.regreport.attestation.ledger;

import com.acme.finance.kit.text.Text;

/** One default attestation rule, with what the planners need to act on it. */
public final class DefaultAttestationRule {
    private final String code;
    private final String label;
    private final String region;
    private final double fxRate;
    private final String ownerId;
    private final double margin;
    private final int attempts;
    private final boolean visible;
    private final boolean active;
    private final int valueDate;
    private DefaultAttestationRuleStatus status;

    public DefaultAttestationRule(
            String code,
            String label,
            String region,
            double fxRate,
            String ownerId,
            double margin,
            int attempts,
            boolean visible,
            boolean active,
            int valueDate,
            DefaultAttestationRuleStatus status) {
        this.code = code;
        this.label = label;
        this.region = region;
        this.fxRate = fxRate;
        this.ownerId = ownerId;
        this.margin = margin;
        this.attempts = attempts;
        this.visible = visible;
        this.active = active;
        this.valueDate = valueDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getRegion() {
        return region;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public double getMargin() {
        return margin;
    }

    public int getAttempts() {
        return attempts;
    }

    public boolean isVisible() {
        return visible;
    }

    public boolean isActive() {
        return active;
    }

    public int getValueDate() {
        return valueDate;
    }

    public DefaultAttestationRuleStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultAttestationRuleStatus status) {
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

    public boolean canMoveTo(DefaultAttestationRuleStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == DefaultAttestationRuleStatus.REVOKED;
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
                return next == DefaultAttestationRuleStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(DefaultAttestationRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default attestation rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "default attestation rule", code);
    }

    public double effectiveVolume() {
        return Math.round((double) valueDate * fxRate * 100.0) / 100.0;
    }

    public DefaultAttestationRule copy() {
        return new DefaultAttestationRule(
                code,
                label,
                region,
                fxRate,
                ownerId,
                margin,
                attempts,
                visible,
                active,
                valueDate,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
