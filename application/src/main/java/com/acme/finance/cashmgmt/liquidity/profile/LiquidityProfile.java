package com.acme.finance.cashmgmt.liquidity.profile;

import com.acme.finance.kit.text.Text;

/** A liquidity profile as the liquidity team keeps it. */
public final class LiquidityProfile {
    private final String code;
    private final String title;
    private final String fiscalPeriod;
    private int endsAt;
    private int revision;
    private final String glAccount;
    private final boolean approved;
    private final double exposure;
    private final double ceiling;
    private final double weight;
    private LiquidityProfileStatus status;

    public LiquidityProfile(
            String code,
            String title,
            String fiscalPeriod,
            int endsAt,
            int revision,
            String glAccount,
            boolean approved,
            double exposure,
            double ceiling,
            double weight,
            LiquidityProfileStatus status) {
        this.code = code;
        this.title = title;
        this.fiscalPeriod = fiscalPeriod;
        this.endsAt = endsAt;
        this.revision = revision;
        this.glAccount = glAccount;
        this.approved = approved;
        this.exposure = exposure;
        this.ceiling = ceiling;
        this.weight = weight;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public boolean isApproved() {
        return approved;
    }

    public double getExposure() {
        return exposure;
    }

    public double getCeiling() {
        return ceiling;
    }

    public double getWeight() {
        return weight;
    }

    public LiquidityProfileStatus getStatus() {
        return status;
    }

    public void setStatus(LiquidityProfileStatus status) {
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

    public boolean canMoveTo(LiquidityProfileStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == LiquidityProfileStatus.RESOLVED;
            }
            case RESOLVED -> {
                return next == LiquidityProfileStatus.REOPENED || next == LiquidityProfileStatus.ARCHIVED;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(LiquidityProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("liquidity profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double projectedLoad() {
        return Math.round(((double) revision - exposure) * 100.0) / 100.0;
    }

    public LiquidityProfile copy() {
        return new LiquidityProfile(
                code,
                title,
                fiscalPeriod,
                endsAt,
                revision,
                glAccount,
                approved,
                exposure,
                ceiling,
                weight,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
