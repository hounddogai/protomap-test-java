package com.acme.finance.spendctl.policybreach.plan;

import com.acme.finance.kit.text.Text;

/** A rolling policy breach segment as the policy breach team keeps it. */
public final class RollingPolicyBreachSegment {
    private String code;
    private String label;
    private final String entityCode;
    private int expiresAt;
    private String country;
    private final String ledgerCode;
    private final String channel;
    private RollingPolicyBreachSegmentStatus status;

    public RollingPolicyBreachSegment(
            String code,
            String label,
            String entityCode,
            int expiresAt,
            String country,
            String ledgerCode,
            String channel,
            RollingPolicyBreachSegmentStatus status) {
        this.code = code;
        this.label = label;
        this.entityCode = entityCode;
        this.expiresAt = expiresAt;
        this.country = country;
        this.ledgerCode = ledgerCode;
        this.channel = channel;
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

    public String getEntityCode() {
        return entityCode;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public String getChannel() {
        return channel;
    }

    public RollingPolicyBreachSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(RollingPolicyBreachSegmentStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RollingPolicyBreachSegmentStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == RollingPolicyBreachSegmentStatus.REOPENED || next == RollingPolicyBreachSegmentStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == RollingPolicyBreachSegmentStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(RollingPolicyBreachSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling policy breach segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "rolling policy breach segment", code);
    }

    public double measuredValue() {
        return (double) expiresAt;
    }

    public RollingPolicyBreachSegment copy() {
        return new RollingPolicyBreachSegment(code, label, entityCode, expiresAt, country, ledgerCode, channel, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
