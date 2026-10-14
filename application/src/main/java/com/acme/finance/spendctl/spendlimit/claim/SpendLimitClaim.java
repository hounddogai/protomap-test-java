package com.acme.finance.spendctl.spendlimit.claim;

import com.acme.finance.kit.text.Text;

/** A spend limit claim. Its code is unique within a tenant. */
public final class SpendLimitClaim {
    private final String code;
    private final String label;
    private final String title;
    private int startsAt;
    private final String costCenter;
    private final int tenorDays;
    private final double threshold;
    private final int endsAt;
    private final boolean approved;
    private SpendLimitClaimStatus status;

    public SpendLimitClaim(
            String code,
            String label,
            String title,
            int startsAt,
            String costCenter,
            int tenorDays,
            double threshold,
            int endsAt,
            boolean approved,
            SpendLimitClaimStatus status) {
        this.code = code;
        this.label = label;
        this.title = title;
        this.startsAt = startsAt;
        this.costCenter = costCenter;
        this.tenorDays = tenorDays;
        this.threshold = threshold;
        this.endsAt = endsAt;
        this.approved = approved;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getTitle() {
        return title;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public double getThreshold() {
        return threshold;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public boolean isApproved() {
        return approved;
    }

    public SpendLimitClaimStatus getStatus() {
        return status;
    }

    public void setStatus(SpendLimitClaimStatus status) {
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

    public boolean canMoveTo(SpendLimitClaimStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == SpendLimitClaimStatus.PENDING || next == SpendLimitClaimStatus.SUSPENDED;
            }
            case PENDING -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(SpendLimitClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("spend limit claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double netValue() {
        return Math.round(((double) endsAt + (double) startsAt) * 100.0) / 100.0;
    }

    public SpendLimitClaim copy() {
        return new SpendLimitClaim(
                code,
                label,
                title,
                startsAt,
                costCenter,
                tenorDays,
                threshold,
                endsAt,
                approved,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
