package com.acme.finance.credit.collateral.target;

import com.acme.finance.kit.text.Text;

/** A primary collateral target. Its code is unique within a tenant. */
public final class PrimaryCollateralTarget {
    private final String code;
    private final String title;
    private final double margin;
    private final double ceiling;
    private final double fxRate;
    private int startsAt;
    private PrimaryCollateralTargetStatus status;

    public PrimaryCollateralTarget(
            String code,
            String title,
            double margin,
            double ceiling,
            double fxRate,
            int startsAt,
            PrimaryCollateralTargetStatus status) {
        this.code = code;
        this.title = title;
        this.margin = margin;
        this.ceiling = ceiling;
        this.fxRate = fxRate;
        this.startsAt = startsAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getMargin() {
        return margin;
    }

    public double getCeiling() {
        return ceiling;
    }

    public double getFxRate() {
        return fxRate;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public PrimaryCollateralTargetStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryCollateralTargetStatus status) {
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

    public boolean canMoveTo(PrimaryCollateralTargetStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED, REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == PrimaryCollateralTargetStatus.REVOKED || next == PrimaryCollateralTargetStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == PrimaryCollateralTargetStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(PrimaryCollateralTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary collateral target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double effectiveExposure() {
        return Math.round(margin * ceiling * 100.0) / 100.0;
    }

    public PrimaryCollateralTarget copy() {
        return new PrimaryCollateralTarget(code, title, margin, ceiling, fxRate, startsAt, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
