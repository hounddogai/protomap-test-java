package com.acme.finance.credit.covenant.tier;

import com.acme.finance.kit.text.Text;

/** One weighted covenant tier, with what the planners need to act on it. */
public final class WeightedCovenantTier {
    private String code;
    private String label;
    private int revision;
    private final String phone;
    private String ownerId;
    private final double principal;
    private final double threshold;
    private WeightedCovenantTierStatus status;

    public WeightedCovenantTier(
            String code,
            String label,
            int revision,
            String phone,
            String ownerId,
            double principal,
            double threshold,
            WeightedCovenantTierStatus status) {
        this.code = code;
        this.label = label;
        this.revision = revision;
        this.phone = phone;
        this.ownerId = ownerId;
        this.principal = principal;
        this.threshold = threshold;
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

    public String getPhone() {
        return phone;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public double getPrincipal() {
        return principal;
    }

    public double getThreshold() {
        return threshold;
    }

    public WeightedCovenantTierStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedCovenantTierStatus status) {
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

    public boolean canMoveTo(WeightedCovenantTierStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == WeightedCovenantTierStatus.SUSPENDED || next == WeightedCovenantTierStatus.CLOSED;
            }
            case ACTIVE -> {
                return next == WeightedCovenantTierStatus.SUSPENDED || next == WeightedCovenantTierStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == WeightedCovenantTierStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(WeightedCovenantTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted covenant tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "weighted covenant tier", code);
    }

    public double effectiveExposure() {
        return Math.round((threshold - (double) revision) * 100.0) / 100.0;
    }

    public WeightedCovenantTier copy() {
        return new WeightedCovenantTier(code, label, revision, phone, ownerId, principal, threshold, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
