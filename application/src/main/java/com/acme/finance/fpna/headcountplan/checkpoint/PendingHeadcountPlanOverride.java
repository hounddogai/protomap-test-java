package com.acme.finance.fpna.headcountplan.checkpoint;

import com.acme.finance.kit.text.Text;

/** A pending headcount plan override as the headcount plan team keeps it. */
public final class PendingHeadcountPlanOverride {
    private final String code;
    private String label;
    private final String phone;
    private String region;
    private final boolean active;
    private final String currency;
    private final double score;
    private PendingHeadcountPlanOverrideStatus status;

    public PendingHeadcountPlanOverride(
            String code,
            String label,
            String phone,
            String region,
            boolean active,
            String currency,
            double score,
            PendingHeadcountPlanOverrideStatus status) {
        this.code = code;
        this.label = label;
        this.phone = phone;
        this.region = region;
        this.active = active;
        this.currency = currency;
        this.score = score;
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

    public String getPhone() {
        return phone;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public boolean isActive() {
        return active;
    }

    public String getCurrency() {
        return currency;
    }

    public double getScore() {
        return score;
    }

    public PendingHeadcountPlanOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(PendingHeadcountPlanOverrideStatus status) {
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

    public boolean canMoveTo(PendingHeadcountPlanOverrideStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == PendingHeadcountPlanOverrideStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(PendingHeadcountPlanOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending headcount plan override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double measuredValue() {
        return score;
    }

    public PendingHeadcountPlanOverride copy() {
        return new PendingHeadcountPlanOverride(code, label, phone, region, active, currency, score, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
